package com.example.inz.controllers;

import com.example.inz.services.GymLocationService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/cities/gymlocation")
public class GymLocationController {
    private GymLocationService service;
    public GymLocationController(GymLocationService gymLocationService)
    {
        this.service = gymLocationService;
    }
}
