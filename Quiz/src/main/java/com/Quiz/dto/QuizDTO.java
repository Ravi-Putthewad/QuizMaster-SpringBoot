package com.Quiz.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuizDTO {
    private Long id;
    private String title;
    private String description;
    private List<QuestionDTO> questions;
}
