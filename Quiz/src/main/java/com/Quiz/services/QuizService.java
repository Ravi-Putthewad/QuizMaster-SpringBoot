package com.Quiz.services;

import com.Quiz.entities.Option;
import com.Quiz.entities.Question;
import com.Quiz.entities.Quiz;
//import com.Quiz.repositories.OptionRepo; // (we didn't create this repo, but can use QuestionRepo to manage options via cascade)
import com.Quiz.repositories.QuestionRepo;
import com.Quiz.repositories.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizRepo quizRepo;

    @Autowired
    private QuestionRepo questionRepo;

    public Quiz createQuiz(Quiz quiz) {
        // Make sure options reference parent question (cascade will save)
        if (quiz.getQuestions() != null) {
            for (Question q : quiz.getQuestions()) {
                q.setQuiz(quiz);
                if (q.getOptions() != null) {
                    for (Option o : q.getOptions()) {
                        o.setQuestion(q);
                    }
                }
            }
        }
        return quizRepo.save(quiz);
    }

    public List<Quiz> all() {
        return quizRepo.findAll();
    }

    public Optional<Quiz> get(Long id) {
        return quizRepo.findById(id);
    }

    public Quiz update(Quiz quiz) {
        return quizRepo.save(quiz);
    }

    public void delete(Long id) {
        quizRepo.deleteById(id);
    }
}
