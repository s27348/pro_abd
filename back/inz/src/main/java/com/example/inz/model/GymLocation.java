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
public class GymLocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Name is mandatory")
    @Size(max = 100)
    private String name;

    //asocjacja city -> gymlocation
    @ManyToOne
    @JoinColumn(name = "cityId", nullable = false)
    @ToString.Exclude
    private City city;

    //asocjacja gymlocation -> workout
    @OneToMany(mappedBy = "gymLocation", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Workout> workoutSet;
}
