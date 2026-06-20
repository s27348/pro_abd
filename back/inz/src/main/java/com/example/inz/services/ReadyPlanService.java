package com.example.inz.services;

import com.example.inz.DTOs.ExerciseDTOs.ExerciseDTO;
import com.example.inz.DTOs.ReadyPlansDTOs.ReadyPlanDetailsDTO;
import com.example.inz.DTOs.ReadyPlansDTOs.ReadyPlansDTO;
import com.example.inz.model.Exercise;
import com.example.inz.model.ReadyPlan;
import com.example.inz.model.ReadyPlanDetails;
import com.example.inz.repository.ReadyPlanRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReadyPlanService {
    private final ReadyPlanRepository repository;
    public ReadyPlanService(ReadyPlanRepository readyPlanRepository)
    {
        this.repository = readyPlanRepository;
    }

    private List<ReadyPlanDetailsDTO> readyPlanDetailsDTOGetter(ReadyPlan readyPlan)
    {
        List<ReadyPlanDetailsDTO> readyPlansDetailsDTOs = new ArrayList<>();
        for(ReadyPlanDetails details : readyPlan.getReadyPlanDetails())
        {
            Exercise exercise = details.getExercise();
            ExerciseDTO exerciseDTO = ExerciseDTO.builder()
                    .name(exercise.getName())
                    .build();

            ReadyPlanDetailsDTO detailsDTO = ReadyPlanDetailsDTO.builder()
                    .exerciseDTO(exerciseDTO)
                    .targetReps(details.getTargetReps())
                    .targetSets(details.getTargetSets())
                    .build();
            readyPlansDetailsDTOs.add(detailsDTO);
        }
        return readyPlansDetailsDTOs;
    }

    public List<ReadyPlansDTO> getAllReadyPlans()
    {
        List<ReadyPlansDTO> readyPlansDTOList = new ArrayList<>();
        Iterable<ReadyPlan> readyPlans = repository.findAll();

        for(ReadyPlan rp : readyPlans)
        {
            List<ReadyPlanDetailsDTO> readyPlanDetailsDTOList = readyPlanDetailsDTOGetter(rp);
            ReadyPlansDTO dto = ReadyPlansDTO.builder()
                    .id(rp.getId())
                    .name(rp.getName())
                    .description(rp.getDescription())
                    .readyPlanDetailsDTOList(readyPlanDetailsDTOList)
                    .build();
            readyPlansDTOList.add(dto);
        }
        return readyPlansDTOList;
    }
}
