package com.example.inz.services;

import com.example.inz.DTOs.UserDTOs.*;
import com.example.inz.enums.AppUserRole;
import com.example.inz.model.AppUser;
import com.example.inz.repository.AppUserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AppUserService {
    private final AppUserRepository repository;

    public AppUserService(AppUserRepository appUserRepository)
    {
        this.repository = appUserRepository;
    }

    public List<UserAdminInformationDTO> getAllUsers()
    {
        List<UserAdminInformationDTO> usersLIstDTOs = new ArrayList<>();
        Iterable<AppUser> appUsers = repository.findAll();
        for(AppUser u : appUsers)
        {
            if(!u.getAppUserRole().toString().equals("ADMIN"))
            {
                UserAdminInformationDTO dto = UserAdminInformationDTO.builder()
                        .username(u.getUsername())
                        .createdAt(u.getCreatedAt())
                        .build();
                usersLIstDTOs.add(dto);
            }
        }
        return usersLIstDTOs;
    }

    @Transactional
    public void registerNewUser(UserRegisterLoginDTO dto)
    {
        if(repository.existsAppUserByEmail(dto.getEmail()))
        {
            throw new RuntimeException("This email is already used!");
        }
        if(repository.existsAppUserByUsername(dto.getUsername()))
        {
            throw new RuntimeException("This username is already used!");
        }

        AppUser newUser = AppUser.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .appUserRole(AppUserRole.APPUSER)
                .build();

        repository.save(newUser);
    }

    public LoginResponseDTO loginUser(UserRegisterLoginDTO requestDTO)
    {
        Optional<AppUser> userOptional = repository.findAppUserByUsername(requestDTO.getUsername());
        if(userOptional.isEmpty())
        {
            return null;
        }
        AppUser appUser = userOptional.get();
        if(!appUser.getPassword().equals(requestDTO.getPassword()))
        {
            return null;
        }
        return LoginResponseDTO.builder()
                .username(appUser.getUsername())
                .role(appUser.getAppUserRole())
                .build();
    }

    @Transactional
    public void deleteAppUser(String username)
    {
        AppUser deleteUser = repository.findAppUserByUsername(username)
                .orElseThrow(()->new RuntimeException("User: "+username+" does not exist"));
        repository.delete(deleteUser);
    }
}
