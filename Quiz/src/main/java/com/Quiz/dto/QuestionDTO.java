package com.Quiz.dto;

import lombok.Data;

import java.util.List;

@Data
public class QuestionDTO {
    private Long id;
    private String title;
    private boolean multiSelect;
    private List<OptionDTO> options;
}
