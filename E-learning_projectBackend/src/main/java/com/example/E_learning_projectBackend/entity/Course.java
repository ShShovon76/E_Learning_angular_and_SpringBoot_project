package com.example.E_learning_projectBackend.entity;

import com.example.E_learning_projectBackend.enums.Level;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "instructor_id", nullable = false)
    private User instructor;

    private Double price;

    private Double rating;

    private Integer students;

    private String thumbnail;

    private String category;

    @Enumerated(EnumType.STRING)
    private Level level;

    private Integer duration; // in hours

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "is_featured")
    private Boolean isFeatured;

    // Collections stored as JSON or separate table
    @ElementCollection
    @CollectionTable(name = "course_requirements", joinColumns = @JoinColumn(name = "course_id"))
    @Column(name = "requirement")
    private List<String> requirements = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "course_learning_objectives", joinColumns = @JoinColumn(name = "course_id"))
    @Column(name = "learning_objective")
    private List<String> learningObjectives = new ArrayList<>();

    // Relationships
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<eLessons> eLessons = new ArrayList<>();

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Enrollment> enrollments = new ArrayList<>();
}