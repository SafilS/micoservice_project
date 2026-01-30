package com.example.quiz_service.controller;


import com.example.quiz_service.DTO.QuestionDTO;
import com.example.quiz_service.DTO.QuestionSubmitDTO;
import com.example.quiz_service.DTO.QuizDTO;
import com.example.quiz_service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDTO request){
        return quizService.createQuiz(request.getCategory(), request.getNumQuestions(), request.getTitle());
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionDTO>> getQuizById(@PathVariable Integer id){
        return quizService.getQuizByID(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> getResult(@PathVariable Integer id, @RequestBody List<QuestionSubmitDTO> questionSubmitDTO){
        return quizService.getResult(id, questionSubmitDTO);
    }

}
