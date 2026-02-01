package com.result.result_service.controller;


import com.result.result_service.dto.ResultRequest;
import com.result.result_service.entity.Result;
import com.result.result_service.service.ResultService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/result")
@CrossOrigin(origins = "http://localhost:8085")
public class ResultController {

    private final ResultService resultService;
    public ResultController(ResultService resultService) { this.resultService = resultService; }

    @PostMapping("/save")
    public ResponseEntity<Result> save(@RequestBody ResultRequest req) {
        return ResponseEntity.ok(resultService.saveResult(req));
    }

    @GetMapping("/student/{student}")
    public ResponseEntity<List<Result>> getStudentResults(@PathVariable String student) {
        return ResponseEntity.ok(resultService.getStudentResults(student));
    }

    @GetMapping("/teacher/{teacher}")
    public ResponseEntity<List<Result>> getTeacherResults(@PathVariable String teacher) {
        return ResponseEntity.ok(resultService.getTeacherResults(teacher));
    }

    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<List<Result>> getQuizResults(@PathVariable Long quizId) {
        return ResponseEntity.ok(resultService.getQuizResults(quizId));
    }
}
