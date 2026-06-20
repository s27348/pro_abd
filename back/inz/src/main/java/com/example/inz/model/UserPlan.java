package com.example.inz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class UserPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Name is mandatory")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Description is mandatory")
    @Size(max = 1000)
    private String description;

    //asocjacja user-userplan
    @ManyToOne
    @JoinColumn(name = "appUserId", nullable = false)
    @ToString.Exclude
    private AppUser appUser;

    //asocjacja userplan - workout
    @OneToMany(mappedBy = "userPlan", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Workout> workouts;

    @OneToMany(mappedBy = "userPlan", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<UserPlanDetails> userPlanDetails;

}
