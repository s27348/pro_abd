package com.example.inz.repository;

import com.example.inz.model.WorkoutExercise;
import org.springframework.data.repository.CrudRepository;

public interface WorkoutExerciseRepository extends CrudRepository<WorkoutExercise, Integer> {
}
