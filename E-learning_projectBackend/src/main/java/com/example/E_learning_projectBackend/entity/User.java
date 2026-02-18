package com.example.E_learning_projectBackend.entity;

import com.example.E_learning_projectBackend.enums.Role;
import com.example.E_learning_projectBackend.enums.UserStatus;
import jakarta.persistence.*;

import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity {
    private UserStatus status = UserStatus.ACTIVE;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private String avatar;

    @Column(name = "join_date")
    private LocalDateTime joinDate;

    @Column(columnDefinition = "TEXT")
    private String bio;

    private String expertise;

    private String experience;

    @Column(name = "hourly_rate")
    private Double hourlyRate;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<Address> addresses = new HashSet<>();


    private String phone;

    private String location;

    private String website;

    private String twitter;

    private String linkedin;

    private String github;

    @Column(name = "is_verified")
    private Boolean isVerified;

    // Relationships
    @OneToMany(mappedBy = "instructor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Course> courses = new ArrayList<>();

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Enrollment> enrollments = new ArrayList<>();

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<LessonCompletion> completedLessons = new ArrayList<>();
}
