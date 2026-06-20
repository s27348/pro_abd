package com.example.inz.repository;

import com.example.inz.model.BodyMeasurement;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface BodyMeasurementRepository extends CrudRepository<BodyMeasurement, Integer> {
    List<BodyMeasurement> findByAppUserId(UUID userId);
}
