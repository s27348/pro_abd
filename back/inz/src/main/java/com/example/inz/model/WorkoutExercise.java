package com.example.inz.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class WorkoutExercise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    //exercise - workoutexercise - workout
    @ManyToOne
    @JoinColumn(name = "exerciseId", nullable = false)
    @ToString.Exclude
    private Exercise exercise;

    @ManyToOne
    @JoinColumn(name = "workoutId", nullable = false)
    @ToString.Exclude
    private Workout workout;
    //------

    //asocjacja workoutexercise -> workoutSeries
    @OneToMany(mappedBy = "workoutExercise", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<WorkoutSeries> workoutSeries;
}
