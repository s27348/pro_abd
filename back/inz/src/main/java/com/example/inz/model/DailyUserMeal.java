package com.example.inz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class DailyUserMeal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Date cannot be null")
    private Date date;

    //asocjacja dailyusermeal - meal
    @OneToMany(mappedBy = "dailyUserMeal", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Meal> meals;

    //asocjacja user-dailyusermeal
    @ManyToOne
    @JoinColumn(name = "appUserId", nullable = false)
    @ToString.Exclude
    private AppUser appUser;
}
