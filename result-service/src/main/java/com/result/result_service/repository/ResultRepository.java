package com.result.result_service.repository;


import com.result.result_service.entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Long> {
    List<Result> findByStudentUsername(String studentUsername);
    List<Result> findByTeacherUsername(String teacherUsername);
    List<Result> findByQuizId(Long quizId);
}
