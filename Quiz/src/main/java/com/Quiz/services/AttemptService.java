package com.Quiz.services;

import com.Quiz.entities.*;
import com.Quiz.repositories.AttemptRepo;
import com.Quiz.repositories.QuestionRepo;
import com.Quiz.repositories.QuizRepo;
import com.Quiz.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
public class AttemptService {

    @Autowired
    private AttemptRepo attemptRepo;

    @Autowired
    private QuizRepo quizRepo;

    @Autowired
    private QuestionRepo questionRepo;

    @Autowired
    private UserRepo userRepo;

    // Submit answers for entire quiz at once (map questionId -> chosenOptionIds)
    // returns Attempt saved
    public Attempt submitAttempt(Long userId, Long quizId, Map<Long, List<Long>> answersMap) {
        User user = userRepo.findById(userId).orElseThrow();
        Quiz quiz = quizRepo.findById(quizId).orElseThrow();

        Attempt attempt = Attempt.builder()
                .user(user)
                .quiz(quiz)
                .startedAt(Instant.now())
                .build();

        List<AttemptAnswer> answerList = new ArrayList<>();
        int total = quiz.getQuestions().size();
        int correctCount = 0;

        for (Question q : quiz.getQuestions()) {
            List<Long> chosen = answersMap.getOrDefault(q.getId(), Collections.emptyList());
            // compute correctness
            List<Long> correctOptionIds = new ArrayList<>();
            for (Option o : q.getOptions()) {
                if (o.isCorrect()) correctOptionIds.add(o.getId());
            }
            boolean correct;
            Set<Long> chosenSet = new HashSet<>(chosen);
            Set<Long> correctSet = new HashSet<>(correctOptionIds);
            correct = chosenSet.equals(correctSet);

            if (correct) correctCount++;

            AttemptAnswer aa = AttemptAnswer.builder()
                    .attempt(attempt)
                    .question(q)
                    .chosenOptionIds(joinIds(chosen))
                    .correct(correct)
                    .build();
            answerList.add(aa);
        }

        double scorePercent = total == 0 ? 0D : ((double) correctCount / (double) total) * 100d;
        attempt.setScore(scorePercent);
        attempt.setAnswers(answerList);
        attempt.setFinishedAt(Instant.now());

        // ensure bidirectional link
        for (AttemptAnswer aa : answerList) aa.setAttempt(attempt);

        return attemptRepo.save(attempt);
    }

    private String joinIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ids.size(); i++) {
            sb.append(ids.get(i));
            if (i < ids.size() - 1) sb.append(",");
        }
        return sb.toString();
    }

    public List<Attempt> attemptsByUser(Long userId) {
        User user = userRepo.findById(userId).orElseThrow();
        return attemptRepo.findByUser(user);
    }
}
