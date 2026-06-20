package com.example.inz.controllers;

import com.example.inz.DTOs.ReadyPlansDTOs.ReadyPlansDTO;
import com.example.inz.services.ReadyPlanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("api/readyplans")
public class ReadyPlanController {
    private final ReadyPlanService service;
    public ReadyPlanController(ReadyPlanService readyPlanService){
        this.service = readyPlanService;
    }

    @GetMapping
    public List<ReadyPlansDTO> getAllReadyPlans()
    {
        return service.getAllReadyPlans();
    }
}
