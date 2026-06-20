package com.example.inz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Meal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Meal number cannot be null")
    private int mealNumber;

    //asocjacja meal - mealingredient
    @OneToMany(mappedBy = "meal", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<MealIngredient> mealIngredients;

    //asocjacja dailyusermeal - meal
    @ManyToOne
    @JoinColumn(name = "dailyUserMealId", nullable = false)
    @ToString.Exclude
    private DailyUserMeal dailyUserMeal;
}
