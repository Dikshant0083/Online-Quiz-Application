package com.result.result_service.service;


import com.result.result_service.dto.ResultRequest;
import com.result.result_service.entity.Result;
import com.result.result_service.repository.ResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultService {
    private final ResultRepository resultRepository;

    public ResultService(ResultRepository resultRepository) {
        this.resultRepository = resultRepository;
    }

    public Result saveResult(ResultRequest req) {
        Result r = new Result();
        r.setStudentUsername(req.getStudentUsername());
        r.setQuizId(req.getQuizId());
        r.setQuizTitle(req.getQuizTitle());
        r.setTeacherUsername(req.getTeacherUsername());
        r.setScore(req.getScore());
        return resultRepository.save(r);
    }

    public List<Result> getStudentResults(String student) {
        return resultRepository.findByStudentUsername(student);
    }

    public List<Result> getTeacherResults(String teacher) {
        return resultRepository.findByTeacherUsername(teacher);
    }

    public List<Result> getQuizResults(Long quizId) {
        return resultRepository.findByQuizId(quizId);
    }
}
