package com.example.E_learning_projectBackend.dto;

import com.example.E_learning_projectBackend.enums.Role;
import lombok.Data;

@Data
public class UserRequestDTO {
    private String name;
    private String email;
    private String password; // Only for create, ignore for update if needed
    private Role role;
    private String avatar;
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
}
