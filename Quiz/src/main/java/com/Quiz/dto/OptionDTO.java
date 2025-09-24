package com.Quiz.dto;

import lombok.Data;

@Data
public class OptionDTO {
    private Long id;
    private String text;
    // DO NOT include 'correct' when sending to user
}
