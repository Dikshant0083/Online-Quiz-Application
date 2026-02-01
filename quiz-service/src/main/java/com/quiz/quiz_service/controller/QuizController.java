package com.quiz.quiz_service.controller;

import com.quiz.quiz_service.dto.AttemptQuizRequest;
import com.quiz.quiz_service.dto.CreateQuizRequest;
import com.quiz.quiz_service.entity.StudentQuiz;
import com.quiz.quiz_service.util.JwtUtil;
import io.jsonwebtoken.Jwt;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import com.quiz.quiz_service.Service.QuizService;
import com.quiz.quiz_service.entity.Quiz;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/quiz")
@CrossOrigin(origins = "http://localhost:8085")
public class QuizController {

    private final QuizService quizService;
    private final JwtUtil jwtUtil;  // ✅ add this

    public QuizController(QuizService quizService, JwtUtil jwtUtil) {
        this.quizService = quizService;
        this.jwtUtil = jwtUtil;  // ✅ initialize
    }



    // Endpoint for teacher to create a quiz
    @PostMapping("/create")
    public ResponseEntity<Quiz> createQuiz(@RequestBody CreateQuizRequest req) {
        return ResponseEntity.ok(quizService.createQuiz(req));
    }
    @GetMapping("/all")
    public ResponseEntity<List<Quiz>> getAll() {
        return ResponseEntity.ok(quizService.getAllQuizzes());
    }

    // Modified: Endpoint to fetch quizzes created by the authenticated teacher
//    @GetMapping("/teacher")
//    public ResponseEntity<List<Quiz>> getTeacherQuizzes(@AuthenticationPrincipal String teacherUsername) {
//        // Use teacher's username from authentication
//        return ResponseEntity.ok(quizService.getQuizzesByTeacher(teacherUsername));
//    }
    @GetMapping("/teacher")
    public ResponseEntity<List<Quiz>> getTeacherQuizzes(@RequestHeader("Authorization") String token) {
        String teacherUsername = jwtUtil.extractUsername(token.substring(7));
        List<Quiz> quizzes = quizService.getQuizzesByTeacher(teacherUsername);

        if (quizzes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(quizzes);
    }



    // Other endpoints remain unchanged
    @PostMapping("/attempt")
    public ResponseEntity<StudentQuiz> attemptQuiz(@RequestBody AttemptQuizRequest req) {
        return ResponseEntity.ok(quizService.attemptQuiz(req));
    }

    @GetMapping("/student/{student}")
    public ResponseEntity<List<StudentQuiz>> getStudentQuizzes(@PathVariable String student) {
        return ResponseEntity.ok(quizService.getStudentQuizzes(student));
    }

    @GetMapping("/quiz")
    public String quiz(@RequestParam("id") Long id, Model model) {
        model.addAttribute("quizId", id);
        return "quiz"; // renders quiz.html
    }
}
