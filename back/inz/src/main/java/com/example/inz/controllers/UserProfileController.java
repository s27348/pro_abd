package com.example.inz.controllers;

import com.example.inz.DTOs.UserDTOs.UserProfileInformationDTO;
import com.example.inz.services.UserProfileService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/profiles")
public class UserProfileController {
    private final UserProfileService service;
    public UserProfileController(UserProfileService userProfileService)
    {
        this.service = userProfileService;
    }

    @GetMapping("/user/{userId}")
    public UserProfileInformationDTO getUserProfile(@PathVariable UUID userId)
    {
        return service.getAllUserProfileInformation(userId);
    }
}
