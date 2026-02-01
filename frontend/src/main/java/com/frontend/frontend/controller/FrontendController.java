package com.frontend.frontend.controller;
import org.springframework.ui.Model;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FrontendController {

    @GetMapping("/login")
    public String login() {
        return "login";  // Return login.html from templates
    }
    @GetMapping("/register")
    public String register(){
        return "register";
    }
    @GetMapping("/")
    public String home() {
        return "login"; // redirect root to login page
    }
    @GetMapping("/dashboard-student")
    public String studentDashboard() {
        return "dashboard-student";  // Return dashboard-student.html from templates
    }

    @GetMapping("/dashboard-teacher")
    public String teacherDashboard() {
        return "dashboard-teacher";  // Return dashboard-teacher.html from templates
    }

    @GetMapping("/quiz")
    public String quizPage(@RequestParam("id") Long id, Model model) {
        model.addAttribute("quizId", id); // Pass quizId to Thymeleaf
        return "quiz"; // This looks for src/main/resources/templates/quiz.html
    }

    @GetMapping("/result")
    public String result() {
        return "result";  // Return result.html from templates
    }
    @GetMapping("/my-result")
    public String myresult() {
        return "my-result";  // Return result.html from templates
    }
}
