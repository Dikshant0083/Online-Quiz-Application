package com.quiz.quiz_service.repository;

import com.quiz.quiz_service.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizRepository extends JpaRepository<Quiz, Long> {

    // Query to find quizzes by teacher's username
    List<Quiz> findByCreatedBy(String createdBy);
}
