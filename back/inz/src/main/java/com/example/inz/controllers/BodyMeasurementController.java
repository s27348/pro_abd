package com.example.inz.controllers;

import com.example.inz.DTOs.UserDTOs.UserBodyMeasurementDTO;
import com.example.inz.services.BodyMeasurementService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/measurements")
public class BodyMeasurementController {
    private final BodyMeasurementService service;
    public BodyMeasurementController(BodyMeasurementService bodyMeasurementService)
    {
        this.service = bodyMeasurementService;
    }

    @GetMapping("/user/{userId}")
    public List<UserBodyMeasurementDTO> getMeasurementsByUserId(@PathVariable UUID userId)
    {
        return service.getUserMeasurements(userId);
    }
}
