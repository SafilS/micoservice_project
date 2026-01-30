package com.example.quiz_service.feign;

import com.example.quiz_service.DTO.QuestionDTO;
import com.example.quiz_service.DTO.QuestionSubmitDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QUESTION-SERVICE")
public interface QuizInterface {
    @GetMapping("question/generate")
    public ResponseEntity<List<Integer>> generateQuestions(@RequestParam String categoryName, @RequestParam Integer numQuestions);

    @PostMapping("question/getQuestions")
    public ResponseEntity<List<QuestionDTO>> getQuestionsByIds(@RequestBody List<Integer> ids);

    @PostMapping("question/result")
    public ResponseEntity<Integer> getResult(@RequestBody List<QuestionSubmitDTO> responses);
}
