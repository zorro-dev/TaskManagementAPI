package com.zorro.taskmanagement.dto;

import com.zorro.taskmanagement.entity.AppUser;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class UserResponse {

    private UUID id;
    private String fullName;
    private String email;
    private String username;
    private AppUser.Role role;
    private LocalDateTime createdAt;
}
