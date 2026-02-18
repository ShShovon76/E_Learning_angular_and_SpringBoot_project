package com.example.E_learning_projectBackend.service;

import com.example.E_learning_projectBackend.dto.ReviewDTO;
import com.example.E_learning_projectBackend.dto.ReviewRequestDTO;

import java.util.List;

public interface ReviewService {
    ReviewDTO createReview(ReviewRequestDTO reviewRequestDTO, Long studentId);
    ReviewDTO getReviewById(Long id);
    List<ReviewDTO> getReviewsByCourse(Long courseId);
    List<ReviewDTO> getReviewsByStudent(Long studentId);
    ReviewDTO updateReview(Long id, ReviewRequestDTO reviewRequestDTO);
    void deleteReview(Long id);
    Double getAverageRatingByCourse(Long courseId);
    boolean hasStudentReviewedCourse(Long studentId, Long courseId);
}
