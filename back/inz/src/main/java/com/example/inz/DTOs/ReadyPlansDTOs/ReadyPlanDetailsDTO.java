package com.example.inz.DTOs.ReadyPlansDTOs;

import com.example.inz.DTOs.ExerciseDTOs.ExerciseDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReadyPlanDetailsDTO {
    private ExerciseDTO exerciseDTO;
    private int targetSets;
    private int targetReps;
}
