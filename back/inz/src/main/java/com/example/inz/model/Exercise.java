package com.example.inz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class Exercise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Name is mandatory")
    @Size(max=100)
    private String name;

    @NotBlank(message = "Description is mandatory")
    @Size(max = 1000)
    private String description;

    @NotBlank(message = "VideoURL is mandatory")
    @Size(max = 500)
    private String videoURL;

    @NotNull
    @Column(columnDefinition = "decimal(10,2)")
    private Double kcalPerHour;

    //asocjacja bodypart -> exercise_bodypart <- exercise
    @OneToMany(mappedBy = "exercise", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<ExerciseBodyPart> exercise_bodyParts;

    //asocjacja exerciseCategory -> exercise_exercisecategoeries <- exercise
    @OneToMany(mappedBy = "exercise", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<ExerciseExerciseCategories> exercise_exerciseCategories;

    //asocjacja exercise -> workoutexercise
    @OneToMany(mappedBy = "exercise", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<WorkoutExercise> workoutExercises;

    //asocjacja readyplan -> readyplandetails <- exercise
    @OneToMany(mappedBy = "exercise", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<ReadyPlanDetails> readyPlanDetails;

    //asocjacja exercise -> userplandetails <- userplan
    @OneToMany(mappedBy = "exercise", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<UserPlanDetails> userPlanDetails;

}
