package com.example.inz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ExerciseBodyPart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    //asocjacja bodypart -> exercise_bodypart <- exercise
    @ManyToOne
    @JoinColumn(name = "bodypart_id", nullable = false)
    @NotNull
    private BodyPart bodyPart;

    @ManyToOne
    @JoinColumn(name = "exercise_id", nullable = false)
    @NotNull
    private Exercise exercise;
}
