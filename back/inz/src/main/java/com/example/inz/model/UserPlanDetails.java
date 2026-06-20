package com.example.inz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class UserPlanDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    private int targetSets;

    @NotNull
    private int targetReps;

    @Size(max = 10)
    @NotBlank(message = "TargetWeight is mandatory")
    private String targetWeight;

    //asocjacja exercise -> userplandetails <- userplan
    @ManyToOne
    @JoinColumn(name = "userPlanId", nullable = false)
    private UserPlan userPlan;

    @ManyToOne
    @JoinColumn(name="exercise_id", nullable = false)
    private Exercise exercise;
    //----
}
