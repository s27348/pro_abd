package com.example.inz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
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
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Name is mandatory")
    @Size(max = 100)
    private String name;

    @NotNull(message = "kcal field cannot be empty")
    @Column(columnDefinition = "decimal(10,2)")
    @Min(0)
    private Double kcalPer100g;

    @NotNull(message = "protein field cannot be empty")
    @Column(columnDefinition = "decimal(10,2)")
    @Min(0)
    private Double protein;

    @NotNull(message = "fat field cannot be empty")
    @Column(columnDefinition = "decimal(10,2)")
    @Min(0)
    private Double fat;

    @NotNull(message = "carbs field cannot be empty")
    @Column(columnDefinition = "decimal(10,2)")
    @Min(0)
    private Double carbs;

    //asocjacja product - productcategory
    @ManyToOne
    @JoinColumn(name = "ProductCategoryId", nullable = false)
    @ToString.Exclude
    private ProductCategory productCategory;

    //asocjacja product - mealingredient
    @OneToMany(mappedBy = "product", cascade = CascadeType.REMOVE)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<MealIngredient> mealIngredients;
}
