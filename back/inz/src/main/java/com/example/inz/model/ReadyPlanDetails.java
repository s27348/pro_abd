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
public class ReadyPlanDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Target sets cannot be null")
    private int targetSets;

    @NotNull(message = "Targer reps cannot be null")
    private int targetReps;

    //asocjacja readyplan -> readyplandetails <- exercise
    @ManyToOne
    @JoinColumn(name = "readyPlanId", nullable = false)
    private ReadyPlan readyPlan;

    @ManyToOne
    @JoinColumn(name="exercise_id", nullable = false)
    private Exercise exercise;
}
