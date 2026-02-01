package com.question.question_bank_service.repository;


import com.question.question_bank_service.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByCreatedBy(String teacher);
}
