package com.zorro.taskmanagement.dto;

import com.zorro.taskmanagement.entity.AppUser;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class AuthResponse {

    private String token;
    private String tokenType;
    private UUID userId;
    private String username;
    private AppUser.Role role;
}
