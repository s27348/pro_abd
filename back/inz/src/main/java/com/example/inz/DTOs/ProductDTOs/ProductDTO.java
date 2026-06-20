package com.example.inz.DTOs.ProductDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDTO {
    private Integer id;
    private String name;
    private Double kcalPer100g;
    private Double protein;
    private Double fat;
    private Double carbs;
    private CategoryDTO category;
}
