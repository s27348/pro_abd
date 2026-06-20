package com.example.inz.controllers;

import com.example.inz.DTOs.ExerciseDTOs.ExerciseDTO;
import com.example.inz.services.ExerciseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exercises")
@CrossOrigin(origins = "http://localhost:3000")
public class ExerciseController {
    private final ExerciseService service;

    public ExerciseController(ExerciseService exerciseService)
    {
        this.service = exerciseService;
    }

    @GetMapping
    public List<ExerciseDTO> getExercises()
    {
        return  service.getAllExercises();
    }

    @GetMapping("/get/{id}")
    public ExerciseDTO getExercise(@PathVariable Integer id)
    {
        return service.getOneExercise(id);
    }
}
