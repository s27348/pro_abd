package com.example.inz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Playlist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Name is mandatory")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "Url is mandatory")
    @Size(max = 500)
    private String url;

    //asocjacja user-playlist
    @ManyToOne
    @JoinColumn(name = "appUserId", nullable = false)
    @ToString.Exclude
    private AppUser appUser;

    //asocjacja playlist - workout
    @OneToMany(mappedBy = "playlist", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Workout> workoutSet;

}
