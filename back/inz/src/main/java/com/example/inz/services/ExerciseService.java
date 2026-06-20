package com.example.inz.services;

import com.example.inz.DTOs.ExerciseDTOs.BodyPartDTO;
import com.example.inz.DTOs.ExerciseDTOs.ExerciseCategoriesDTO;
import com.example.inz.DTOs.ExerciseDTOs.ExerciseDTO;
import com.example.inz.model.*;
import com.example.inz.repository.ExerciseRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExerciseService {
    private final ExerciseRepository exerciseRepository;

    public ExerciseService(ExerciseRepository exRepository)
    {
        this.exerciseRepository = exRepository;
    }

    //dwie funkcje do odbierania bodyparts i category -- powtarzallo sie dlatego powstaly funkcje
    private List<BodyPartDTO> bodyPartDTOGetter(Exercise ex)
    {
        List<BodyPartDTO> bodyPartDTOs = new ArrayList<>();
        for(ExerciseBodyPart exerciseBodyPart : ex.getExercise_bodyParts())
        {
            BodyPart bodyPart = exerciseBodyPart.getBodyPart();
            BodyPartDTO bodyPartDTO = BodyPartDTO.builder()
                    .id(bodyPart.getId())
                    .name(bodyPart.getName())
                    .build();
            bodyPartDTOs.add(bodyPartDTO);
        }
        return bodyPartDTOs;
    }

    private List<ExerciseCategoriesDTO> exerciseCategoriesDTOGetter(Exercise ex)
    {
        List<ExerciseCategoriesDTO> exerciseCategoriesDTOs = new ArrayList<>();
        for (ExerciseExerciseCategories exerciseExerciseCategories : ex.getExercise_exerciseCategories())
        {
            ExerciseCategory exerciseCategory = exerciseExerciseCategories.getExerciseCategory();
            ExerciseCategoriesDTO exerciseCategoriesDTO = ExerciseCategoriesDTO.builder()
                    .id(exerciseCategory.getId())
                    .name(exerciseCategory.getName())
                    .build();
            exerciseCategoriesDTOs.add(exerciseCategoriesDTO);
        }
        return exerciseCategoriesDTOs;
    }
    //---------

    public List<ExerciseDTO> getAllExercises()
    {
        List<ExerciseDTO> exerciseDTOList = new ArrayList<>();
        Iterable<Exercise> exercises = exerciseRepository.findAll();

        for(Exercise ex : exercises)
        {
            List<BodyPartDTO> bodyPartDTOs = bodyPartDTOGetter(ex);
            List<ExerciseCategoriesDTO> exerciseCategoriesDTOs = exerciseCategoriesDTOGetter(ex);

            ExerciseDTO dto = ExerciseDTO.builder()
                    .id(ex.getId())
                    .name(ex.getName())
                    .kcalPerHour(ex.getKcalPerHour())
                    .videoURL(ex.getVideoURL())
                    .bodyParts(bodyPartDTOs)
                    .categories(exerciseCategoriesDTOs)
                    .build();
            exerciseDTOList.add(dto);
        }
        return exerciseDTOList;
    }

    public ExerciseDTO getOneExercise(Integer id)
    {
        Exercise ex = exerciseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Exercise with id: "+id+" does not exist"));
        List<BodyPartDTO> bodyPartDTOs = bodyPartDTOGetter(ex);
        List<ExerciseCategoriesDTO> exerciseCategoriesDTOs = exerciseCategoriesDTOGetter(ex);

        ExerciseDTO dto = ExerciseDTO.builder()
                .id(ex.getId())
                .name(ex.getName())
                .kcalPerHour(ex.getKcalPerHour())
                .videoURL(ex.getVideoURL())
                .bodyParts(bodyPartDTOs)
                .categories(exerciseCategoriesDTOs)
                .build();
        return dto;
    }
}
