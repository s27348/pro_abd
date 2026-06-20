package com.example.inz.DTOs.UserDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserAdminInformationDTO {
    private String username;
    private LocalDateTime createdAt;
}
