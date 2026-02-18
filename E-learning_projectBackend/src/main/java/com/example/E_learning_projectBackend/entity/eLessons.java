package com.example.E_learning_projectBackend.entity;

import com.example.E_learning_projectBackend.enums.LessonType;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "e_lessons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class eLessons {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

//    @Column(nullable = false, name = "title")
    private String titles;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
//    @Column(name = "type")
    private LessonType types;

    private Integer duration;

    @Column(name = "video_url")
    private String videoUrl;

    @Column(columnDefinition = "TEXT")
    private String content;

    // FIX: rename the reserved keyword "order"
    @Column(name = "lesson_order")
    private Integer order;

    @Column(name = "is_free")
    private Boolean isFree;

    @OneToMany(mappedBy = "eLessons", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<LessonCompletion> completions = new ArrayList<>();
}
