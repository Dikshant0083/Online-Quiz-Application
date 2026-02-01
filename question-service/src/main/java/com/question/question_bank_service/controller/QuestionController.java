package com.question.question_bank_service.controller;


import com.question.question_bank_service.dto.QuestionRequest;
import com.question.question_bank_service.entity.Question;
import com.question.question_bank_service.service.QuestionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    private final QuestionService questionService;
    public QuestionController(QuestionService questionService) { this.questionService = questionService; }

    @PostMapping("/add")
    public ResponseEntity<Question> add(@RequestBody QuestionRequest req) {
        return ResponseEntity.ok(questionService.addQuestion(req));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Question>> getAll() {
        return ResponseEntity.ok(questionService.getAllQuestions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Question> getById(@PathVariable Long id) {
        return ResponseEntity.ok(questionService.getQuestionById(id));
    }

    @GetMapping("/teacher/{teacher}")
    public ResponseEntity<List<Question>> getTeacherQuestions(@PathVariable String teacher) {
        return ResponseEntity.ok(questionService.getTeacherQuestions(teacher));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ResponseEntity.ok("Deleted");
    }
}
