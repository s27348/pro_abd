package com.example.inz.DTOs.ExerciseDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExerciseDTO {
    private Integer id;
    private String name;
    private Double kcalPerHour;
    private String videoURL;
    private List<ExerciseCategoriesDTO> categories;
    private List<BodyPartDTO> bodyParts;
}
