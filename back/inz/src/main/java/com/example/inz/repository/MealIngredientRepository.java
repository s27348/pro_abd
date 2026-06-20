package com.example.inz.repository;

import com.example.inz.model.MealIngredient;
import org.springframework.data.repository.CrudRepository;

public interface MealIngredientRepository extends CrudRepository<MealIngredient, Integer> {
}
