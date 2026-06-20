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
public class ExerciseExerciseCategories {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    //asocjacja exerciseCategory -> exercise_exercisecategoeries <- exercise
    @ManyToOne
    @JoinColumn(name = "exerciseCategory_id", nullable = false)
    @NotNull
    private ExerciseCategory exerciseCategory;

    @ManyToOne
    @JoinColumn(name = "exercise_id", nullable = false)
    @NotNull
    private Exercise exercise;
}
