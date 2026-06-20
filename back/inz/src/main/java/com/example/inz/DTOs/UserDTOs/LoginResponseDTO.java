package com.example.inz.DTOs.UserDTOs;

import com.example.inz.enums.AppUserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class LoginResponseDTO {
    private String username;
    private AppUserRole role;
}
