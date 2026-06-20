package com.example.inz.DTOs.UserDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserBodyMeasurementDTO {
    private String name;
    private Date measurementDate;
    private Double weight;
    private Double height;
}
