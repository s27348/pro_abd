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
public class UserProfileInformationDTO {
    private String username;
    private char gender;
    private Date birthDate;
    private double weight;
    private double height;
    private double dailyKcal;
    private double dailyProtein;
    private double dailyFat;
    private double dailyCarbs;
    private int mealsCount;
    private double wilks;
    private double totalkgs;
}
