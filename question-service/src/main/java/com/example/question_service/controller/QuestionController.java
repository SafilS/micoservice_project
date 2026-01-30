package com.example.question_service.controller;


import com.example.question_service.DTO.QuestionDTO;
import com.example.question_service.DTO.QuestionSubmitDTO;
import com.example.question_service.entity.Question;
import com.example.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @Autowired
    Environment env;

    @GetMapping("allquestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getAllQuestionsByCategory(@PathVariable String category){
        return questionService.getAllQuestionsByCategory(category);
    }

    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);
    }

    @DeleteMapping("delete/{id}")
    public String deleteQuestionById(@PathVariable int id){
        return questionService.deleteQuestionById(id);
    }

    @PutMapping("update")
    public String updateQuestionById(@RequestBody Question question){
        return questionService.updateQuestionById(question);
    }

    @PatchMapping("updateDifficulty")
    public ResponseEntity<String> updateDifficultyById(@RequestBody Question question){
        return questionService.updateDifficultyById(question.getId(), question.getDifficulty());
    }

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> generateQuestions(@RequestParam String categoryName, @RequestParam Integer numQuestions){
        return questionService.generateQuestions(categoryName, numQuestions);
    }

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionDTO>> getQuestionsByIds(@RequestBody List<Integer> ids){
        System.out.println(env.getProperty("local.server.port"));
        return questionService.getQuestionsByIds(ids);
    }

    @PostMapping("result")
    public ResponseEntity<Integer> getResult(@RequestBody List<QuestionSubmitDTO> responses){
        return questionService.getResult(responses);
    }

}
