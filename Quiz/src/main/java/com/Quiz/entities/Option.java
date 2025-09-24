package com.Quiz.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "option_table")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Option {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String text;

    private boolean correct;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question;
}
