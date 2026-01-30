package com.example.question_service.service;

import com.example.question_service.DTO.QuestionDTO;
import com.example.question_service.DTO.QuestionSubmitDTO;
import com.example.question_service.entity.Question;
import com.example.question_service.repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo questionRepo;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try{
            return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }

        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<List<Question>> getAllQuestionsByCategory(String category) {
        try{
            return new ResponseEntity<>(questionRepo.findAllByCategory(category), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        try {
            questionRepo.save(question);
            return new ResponseEntity<>("Success", HttpStatus.CREATED);
        }catch (Exception e){
            e.printStackTrace();
        }

        return new ResponseEntity<>("Question not added", HttpStatus.BAD_REQUEST);
    }

    public String deleteQuestionById(int id) {
        questionRepo.deleteById(id);
        return "Deleted Successfully";
    }

    public String updateQuestionById(Question question) {
        questionRepo.save(question);
        return "Updated";
    }

    public ResponseEntity<String> updateDifficultyById(int id, String difficulty) {
        try {
            Question question = questionRepo.findById(id)
                            .orElseThrow(() -> new RuntimeException("Question not found for id : "+id));
            question.setDifficulty(difficulty);
            questionRepo.save(question);

            return new ResponseEntity<>("Updated difficulty", HttpStatus.CREATED);
        }catch(Exception e){
            e.printStackTrace();
        }

        return new ResponseEntity<>("Failed to update", HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Integer>> generateQuestions(String categoryName, Integer numQuestions) {
        List<Integer> questions = questionRepo.findRandomQuestionsByCategory(categoryName, numQuestions);
        return new ResponseEntity<>( questions, HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionDTO>> getQuestionsByIds(List<Integer> ids) {
        List<QuestionDTO> responses = new ArrayList<>();

        for(int id : ids){
            Question question = questionRepo.findById(id).get();
            QuestionDTO response = new QuestionDTO();
            response.setId(id);
            response.setQuestionTitle(question.getQuestionTitle());
            response.setOptions1(question.getOptions1());
            response.setOptions2(question.getOptions2());
            response.setOptions3(question.getOptions3());
            response.setOptions4(question.getOptions4());

            responses.add(response);
        }
        return new ResponseEntity<>(responses, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getResult(List<QuestionSubmitDTO> responses) {
        int right = 0;
        for(QuestionSubmitDTO response : responses){
            Question question = questionRepo.findById(response.getId()).get();
            if(response.getResponse().equals(question.getRightAnswer()))
                right++;
        }

        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
