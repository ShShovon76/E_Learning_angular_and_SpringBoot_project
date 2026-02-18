package com.example.E_learning_projectBackend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "forum_replies")
@Getter
@Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ForumReply {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String content;

    @ManyToOne
    @JoinColumn(name = "topic_id")
    private ForumTopic topic;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private User author;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "parent_reply_id")
    private ForumReply parentReply; // For nested replies

    @OneToMany(mappedBy = "parentReply")
    private List<ForumReply> childReplies;
}