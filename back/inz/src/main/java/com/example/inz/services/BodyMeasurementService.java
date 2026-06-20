package com.example.inz.services;

import com.example.inz.DTOs.UserDTOs.UserBodyMeasurementDTO;
import com.example.inz.model.BodyMeasurement;
import com.example.inz.repository.BodyMeasurementRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class BodyMeasurementService {
    private final BodyMeasurementRepository repository;
    public BodyMeasurementService(BodyMeasurementRepository bodyMeasurementRepository)
    {
        this.repository = bodyMeasurementRepository;
    }

    public List<UserBodyMeasurementDTO> getUserMeasurements(UUID userId)
    {
        List<BodyMeasurement> measurements = repository.findByAppUserId(userId);
        List<UserBodyMeasurementDTO> dtoList = new ArrayList<>();

        for(BodyMeasurement bm : measurements)
        {
            UserBodyMeasurementDTO dto = UserBodyMeasurementDTO.builder()
                    .name(bm.getAppUser().getUsername())
                    .measurementDate(bm.getMeasurementDate())
                    .weight(bm.getWeight())
                    .height(bm.getHeight())
                    .build();
            dtoList.add(dto);
        }
        return dtoList;
    }
}
