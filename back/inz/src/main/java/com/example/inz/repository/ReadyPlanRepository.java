package com.example.inz.repository;

import com.example.inz.model.ReadyPlan;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface ReadyPlanRepository extends CrudRepository<ReadyPlan, Integer> {
    Optional<ReadyPlan> findByName(String name);
}
