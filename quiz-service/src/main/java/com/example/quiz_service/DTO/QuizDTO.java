package com.example.quiz_service.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class QuizDTO {
    private String category;
    private Integer numQuestions;
    private String title;
}
