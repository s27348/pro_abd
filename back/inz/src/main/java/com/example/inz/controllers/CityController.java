package com.example.inz.controllers;

import com.example.inz.DTOs.LocationDTOs.CityDTO;
import com.example.inz.DTOs.LocationDTOs.GymLocationDTO;
import com.example.inz.services.CityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/cities")
public class CityController {
    private final CityService cityService;
    public CityController(CityService cs)
    {
        this.cityService = cs;
    }

    @GetMapping
    public List<CityDTO> getAllCities()
    {
        return cityService.getListOfCities();
    }

    @GetMapping("/{cityId}/gyms")
    public List<GymLocationDTO> getGymsForCity(@PathVariable Integer cityId)
    {
        return cityService.getGymsByCityId(cityId);
    }
}
