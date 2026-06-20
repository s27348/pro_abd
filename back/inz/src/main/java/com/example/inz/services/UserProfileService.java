package com.example.inz.services;

import com.example.inz.DTOs.UserDTOs.UserProfileInformationDTO;
import com.example.inz.model.UserProfile;
import com.example.inz.repository.UserProfileRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserProfileService {
    private final UserProfileRepository repository;
    public UserProfileService(UserProfileRepository userProfileRepository)
    {
        this.repository = userProfileRepository;
    }

    public UserProfileInformationDTO getAllUserProfileInformation(UUID userId)
    {
        UserProfile user = repository.findByAppUser_Id(userId).orElseThrow(() -> new RuntimeException("User does not exist"));
        UserProfileInformationDTO dto = UserProfileInformationDTO.builder()
                .username(user.getAppUser().getUsername())
                .gender(user.getGender())
                .birthDate(user.getBirthDate())
                .weight(user.getWeight())
                .height(user.getHeight())
                .dailyKcal(user.getDailyKcal())
                .dailyProtein(user.getDailyProtein())
                .dailyFat(user.getDailyFat())
                .dailyCarbs(user.getDailyCarbs())
                .mealsCount(user.getMealsCount())
                .wilks(user.getWilks())
                .totalkgs(user.getTotalKGs())
                .build();
        return dto;
    }
}
