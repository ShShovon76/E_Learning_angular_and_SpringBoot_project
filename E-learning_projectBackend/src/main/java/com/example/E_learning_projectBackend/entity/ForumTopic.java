package com.example.E_learning_projectBackend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "forum_topics")
@Getter @Setter @NoArgsConstructor
@AllArgsConstructor @Builder
public class ForumTopic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private User author;

    private LocalDateTime createdAt;
    private Boolean isPinned;
    private Integer viewCount;

    @OneToMany(mappedBy = "topic", cascade = CascadeType.ALL)
    private List<ForumReply> replies;
}
