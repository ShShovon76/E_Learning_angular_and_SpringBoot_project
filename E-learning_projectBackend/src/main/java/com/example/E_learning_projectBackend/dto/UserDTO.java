package com.example.E_learning_projectBackend.dto;

import com.example.E_learning_projectBackend.enums.Role;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private Role role;
    private String avatar;
    private LocalDateTime joinDate;
    private String bio;
    private String expertise;
    private String experience;
    private Double hourlyRate;
    private String phone;
    private String location;
    private String website;
    private String twitter;
    private String linkedin;
    private String github;
    private Boolean isVerified;
}
