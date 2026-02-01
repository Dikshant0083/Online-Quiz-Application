package com.quiz.quiz_service.Service;


import com.quiz.quiz_service.dto.AttemptQuizRequest;
import com.quiz.quiz_service.dto.CreateQuizRequest;
import com.quiz.quiz_service.dto.ResultRequest;
import com.quiz.quiz_service.entity.Quiz;
import com.quiz.quiz_service.entity.StudentQuiz;
import com.quiz.quiz_service.repository.QuizRepository;
import com.quiz.quiz_service.repository.StudentQuizRepository;
import org.springframework.stereotype.Service;
import com.quiz.quiz_service.config.AppConfig;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class QuizService {
    private final QuizRepository quizRepository;

    private final StudentQuizRepository studentQuizRepository;
    private final RestTemplate restTemplate;
    public QuizService(QuizRepository quizRepository,
                       StudentQuizRepository studentQuizRepository,RestTemplate restTemplate) {
        this.quizRepository = quizRepository;
        this.studentQuizRepository = studentQuizRepository;
        this.restTemplate=restTemplate;
    }

    public Quiz createQuiz(CreateQuizRequest req) {
        Quiz quiz = new Quiz();
        quiz.setTitle(req.getTitle());
        quiz.setCreatedBy(req.getTeacherUsername());
//        quiz.setQuestionIds(req.getQuestionIds());
        return quizRepository.save(quiz);
    }

    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }
    // New method to fetch quizzes by the teacher's username
    public List<Quiz> getQuizzesByTeacher(String teacherUsername) {
        // Query the database for quizzes created by the authenticated teacher
        return quizRepository.findByCreatedBy(teacherUsername);
    }

//    public StudentQuiz attemptQuiz(AttemptQuizRequest req) {
//        // 🚨 For now, we fake scoring (later integrate with Question Service)
//        int score = req.getAnswers().size(); // placeholder: 1 point per question attempted
//
//        StudentQuiz sq = new StudentQuiz();
//        sq.setQuizId(req.getQuizId());
//        sq.setStudentUsername(req.getStudentUsername());
//        sq.setCompleted(true);
//        sq.setScore(score);
//
//        return studentQuizRepository.save(sq);
//    }
public StudentQuiz attemptQuiz(AttemptQuizRequest req) {
    // 1️⃣ Calculate score (placeholder for now)
    int score = req.getAnswers().size();

    // 2️⃣ Save in quiz-service DB
    StudentQuiz sq = new StudentQuiz();
    sq.setQuizId(req.getQuizId());
    sq.setStudentUsername(req.getStudentUsername());
    sq.setCompleted(true);
    sq.setScore(score);

    studentQuizRepository.save(sq);

    // 3️⃣ Also push result to result-service
    Quiz quiz = quizRepository.findById(req.getQuizId()).orElseThrow();
    ResultRequest resultReq = new ResultRequest();
    resultReq.setStudentUsername(req.getStudentUsername());
    resultReq.setQuizId(req.getQuizId());
    resultReq.setQuizTitle(quiz.getTitle());
    resultReq.setTeacherUsername(quiz.getCreatedBy());
    resultReq.setScore(score);

    restTemplate.postForObject("http://localhost:8084/result/save", resultReq, Void.class);

    return sq;
}

    public List<StudentQuiz> getStudentQuizzes(String studentUsername) {
        return studentQuizRepository.findByStudentUsername(studentUsername);
    }
    public List<StudentQuiz> getResultsByQuiz(Long quizId) {
        return studentQuizRepository.findByQuizId(quizId);
    }
}
