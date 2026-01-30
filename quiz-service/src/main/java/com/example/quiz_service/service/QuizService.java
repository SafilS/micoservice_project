package com.example.quiz_service.service;

import com.example.quiz_service.DTO.QuestionDTO;
import com.example.quiz_service.DTO.QuestionSubmitDTO;
import com.example.quiz_service.entity.Quiz;
import com.example.quiz_service.feign.QuizInterface;
import com.example.quiz_service.repository.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {

    @Autowired
    public QuizRepo quizRepo;

    @Autowired
    QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        try {

            List<Integer> questionIds = quizInterface.generateQuestions(category, numQ).getBody();

            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestionIds(questionIds);
            quizRepo.save(quiz);

            return new ResponseEntity<>("Created", HttpStatus.OK);
        } catch (RuntimeException e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>("Error", HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<QuestionDTO>> getQuizByID(Integer id) {
        try{
            Quiz quizById = getQuiz(id);
            List<Integer> questionIdsFromDB = quizById.getQuestionIds();

            List<QuestionDTO> questionDTOS = quizInterface.getQuestionsByIds(questionIdsFromDB).getBody();

            return new ResponseEntity<>(questionDTOS, HttpStatus.OK);

        }catch (Exception e){
            e.printStackTrace();
        }

        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<Integer> getResult(Integer id, List<QuestionSubmitDTO> responses) {
        try{
            ResponseEntity<Integer> score = quizInterface.getResult(responses);
            return score;
        }catch (Exception e){
            e.printStackTrace();
        }

        return new ResponseEntity<>(0, HttpStatus.BAD_REQUEST);
    }

    public Quiz getQuiz(int id){
        Quiz quizById = quizRepo.findById(id).get();

        return quizById;
    }

}
