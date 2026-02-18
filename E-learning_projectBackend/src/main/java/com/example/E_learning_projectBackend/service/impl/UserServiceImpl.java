package com.example.E_learning_projectBackend.service.impl;

import com.example.E_learning_projectBackend.dto.UserDTO;
import com.example.E_learning_projectBackend.dto.UserRequestDTO;
import com.example.E_learning_projectBackend.entity.User;
import com.example.E_learning_projectBackend.enums.Role;
import com.example.E_learning_projectBackend.repository.UserRepository;
import com.example.E_learning_projectBackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public UserDTO createUser(UserRequestDTO userRequestDTO) {
        if (existsByEmail(userRequestDTO.getEmail())) {
            throw new RuntimeException("User with email already exists");
        }

        User user = modelMapper.map(userRequestDTO, User.class);
        user.setJoinDate(LocalDateTime.now());
        user.setIsVerified(false);

        // Set default values for optional fields
        if (user.getIsVerified() == null) {
            user.setIsVerified(false);
        }

        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserDTO.class);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> modelMapper.map(user, UserDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return modelMapper.map(user, UserDTO.class);
    }

    @Override
    public UserDTO getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        return modelMapper.map(user, UserDTO.class);
    }

    @Override
    public UserDTO updateUser(Long id, UserRequestDTO userRequestDTO) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        // Update only non-null fields
        if (userRequestDTO.getName() != null) {
            existingUser.setName(userRequestDTO.getName());
        }
        if (userRequestDTO.getEmail() != null) {
            existingUser.setEmail(userRequestDTO.getEmail());
        }
        if (userRequestDTO.getAvatar() != null) {
            existingUser.setAvatar(userRequestDTO.getAvatar());
        }
        if (userRequestDTO.getBio() != null) {
            existingUser.setBio(userRequestDTO.getBio());
        }
        if (userRequestDTO.getExpertise() != null) {
            existingUser.setExpertise(userRequestDTO.getExpertise());
        }
        if (userRequestDTO.getExperience() != null) {
            existingUser.setExperience(userRequestDTO.getExperience());
        }
        if (userRequestDTO.getHourlyRate() != null) {
            existingUser.setHourlyRate(userRequestDTO.getHourlyRate());
        }
        if (userRequestDTO.getPhone() != null) {
            existingUser.setPhone(userRequestDTO.getPhone());
        }
        if (userRequestDTO.getLocation() != null) {
            existingUser.setLocation(userRequestDTO.getLocation());
        }
        if (userRequestDTO.getWebsite() != null) {
            existingUser.setWebsite(userRequestDTO.getWebsite());
        }
        if (userRequestDTO.getTwitter() != null) {
            existingUser.setTwitter(userRequestDTO.getTwitter());
        }
        if (userRequestDTO.getLinkedin() != null) {
            existingUser.setLinkedin(userRequestDTO.getLinkedin());
        }
        if (userRequestDTO.getGithub() != null) {
            existingUser.setGithub(userRequestDTO.getGithub());
        }

        User updatedUser = userRepository.save(existingUser);
        return modelMapper.map(updatedUser, UserDTO.class);
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        userRepository.delete(user);
    }

    @Override
    public List<UserDTO> getUsersByRole(Role role) {
        return userRepository.findByRole(role)
                .stream()
                .map(user -> modelMapper.map(user, UserDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO getInstructorProfile(Long id) {
        User instructor = userRepository.findByIdAndRole(id, Role.INSTRUCTOR)
                .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + id));
        return modelMapper.map(instructor, UserDTO.class);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public User getEntityById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }
}
