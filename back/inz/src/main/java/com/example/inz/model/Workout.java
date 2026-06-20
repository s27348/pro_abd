package com.example.inz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Date;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Workout {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Note is mandatory")
    @Size(max = 1000)
    private String note;

    @NotNull(message = "Rating cannot be null")
    @Column(columnDefinition = "decimal(2,1)")
    private Double rating;

    @NotNull
    private Date startTime;

    @NotNull
    private Date endTime;

    //asocjacja workout -> workoutexercise <- exercise
    @OneToMany(mappedBy = "workout", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<WorkoutExercise> workoutExercises;

    //asocjacja userplan -> workout
    @ManyToOne
    @JoinColumn(name = "UserPlanId", nullable = true)
    @ToString.Exclude
    private UserPlan userPlan;

    //asocjacja playlist -> workout
    @ManyToOne
    @JoinColumn(name = "PlaylistId", nullable = true)
    @ToString.Exclude
    private Playlist playlist;

    //asocjacja gymlocation -> workout
    @ManyToOne
    @JoinColumn(name = "GymLocationId", nullable = true)
    @ToString.Exclude
    private GymLocation gymLocation;

    //asocjacja readyplan -> workout
    @ManyToOne
    @JoinColumn(name = "ReadyPlanId", nullable = true)
    @ToString.Exclude
    private ReadyPlan readyPlan;

    //asocjacja user -> workout
    @ManyToOne
    @JoinColumn(name = "AppUserId", nullable = false)
    @ToString.Exclude
    private AppUser appUser;
}
