package com.example.inz.DTOs.ExerciseDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExerciseCategoriesDTO {
    private Integer id;
    private String name;
}
