package com.example.E_learning_projectBackend.service;

import com.example.E_learning_projectBackend.dto.UserDTO;
import com.example.E_learning_projectBackend.dto.UserRequestDTO;
import com.example.E_learning_projectBackend.entity.User;
import com.example.E_learning_projectBackend.enums.Role;

import java.util.List;

public interface UserService {
    UserDTO createUser(UserRequestDTO userRequestDTO);
    List<UserDTO> getAllUsers();
    UserDTO getUserById(Long id);
    UserDTO getUserByEmail(String email);
    UserDTO updateUser(Long id, UserRequestDTO userRequestDTO);
    void deleteUser(Long id);
    List<UserDTO> getUsersByRole(Role role);
    UserDTO getInstructorProfile(Long id);
    boolean existsByEmail(String email);
    User getEntityById(Long id);
}
