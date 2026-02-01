package com.quiz.quiz_service.repository;



import com.quiz.quiz_service.entity.StudentQuiz;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentQuizRepository extends JpaRepository<StudentQuiz, Long> {
    List<StudentQuiz> findByStudentUsername(String studentUsername);
    List<StudentQuiz> findByQuizId(Long quizId);
}
