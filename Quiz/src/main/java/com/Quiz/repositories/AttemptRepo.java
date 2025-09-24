package com.Quiz.repositories;

import com.Quiz.entities.Attempt;
import com.Quiz.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttemptRepo extends JpaRepository<Attempt, Long> {
    List<Attempt> findByUser(User user);
}
