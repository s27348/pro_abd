package com.example.inz.repository;

import com.example.inz.model.BodyMeasurement;
import com.example.inz.model.BodyPart;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface BodyPartRepository extends CrudRepository<BodyPart, Integer> {
}
