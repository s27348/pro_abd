package com.example.inz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class WorkoutSeries {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Set number cannot be null")
    private int setNumber;

    @NotNull(message = "Weight cannot be null")
    @Column(columnDefinition = "decimal(10,2)")
    private double weight;

    @NotNull(message = "Reps cannot be null")
    private int reps;

    //asocjacja workoutexercise -> wokoutseries
    @ManyToOne
    @JoinColumn(name = "workoutExerciseId", nullable = false)
    @ToString.Exclude
    private WorkoutExercise workoutExercise;
}
