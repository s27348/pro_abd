package com.example.inz.DTOs.LocationDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GymLocationDTO {
    private String name;
    private String cityName;
}
