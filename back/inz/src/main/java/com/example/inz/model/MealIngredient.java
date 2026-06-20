package com.example.inz.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class MealIngredient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "weight field cannot be empty")
    @Column(columnDefinition = "decimal(10,2)")
    @Min(0)
    private Double weight;


    //asocjacje product - mealingredient - meal
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    @NotNull
    private Product product;

    @ManyToOne
    @JoinColumn(name = "meal_id", nullable = false)
    @NotNull
    private Meal meal;
    //----

}