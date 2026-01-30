package com.example.question_service.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class QuestionDTO {
    private int id;
    private String questionTitle;
    private String options1;
    private String options2;
    private String options3;
    private String options4;

}
