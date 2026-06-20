package com.example.inz.controllers;

import com.example.inz.DTOs.UserDTOs.*;
import com.example.inz.services.AppUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")
public class AppUserController {
    private final AppUserService service;

    public AppUserController(AppUserService appUserService)
    {
        this.service = appUserService;
    }
    @GetMapping
    public List<UserAdminInformationDTO> getAllUsers()
    {
        return service.getAllUsers();
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserRegisterLoginDTO dto)
    {
        try {
            service.registerNewUser(dto);
            return ResponseEntity.ok("New acc has been added");
        } catch (Exception e)
        {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody UserRegisterLoginDTO requestDTO)
    {
        LoginResponseDTO userDetailsReactDTO = service.loginUser(requestDTO);
        if(userDetailsReactDTO == null)
        {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Niepoprawny login lub hasło");
        }
        return ResponseEntity.ok(userDetailsReactDTO);
    }

    @DeleteMapping("/delete/{username}")
    public ResponseEntity<String> deleteUser(@PathVariable String username)
    {
        try {
            service.deleteAppUser(username);
            return ResponseEntity.ok("User: " + username + " has been deleted");
        } catch (Exception e)
        {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}
