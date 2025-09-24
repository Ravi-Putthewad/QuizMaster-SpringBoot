package com.Quiz.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "attempt_answer")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttemptAnswer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Attempt attempt;

    @ManyToOne
    private Question question;

    // store the chosen options as a simple CSV for simplicity
    @Column(length = 1000)
    private String chosenOptionIds; // e.g. "3,4"

    private boolean correct;
}
