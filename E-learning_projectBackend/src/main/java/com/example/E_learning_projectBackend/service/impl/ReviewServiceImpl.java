package com.example.E_learning_projectBackend.service.impl;

import com.example.E_learning_projectBackend.dto.ReviewDTO;
import com.example.E_learning_projectBackend.dto.ReviewRequestDTO;
import com.example.E_learning_projectBackend.entity.Course;
import com.example.E_learning_projectBackend.entity.Review;
import com.example.E_learning_projectBackend.entity.User;
import com.example.E_learning_projectBackend.repository.CourseRepository;
import com.example.E_learning_projectBackend.repository.ReviewRepository;
import com.example.E_learning_projectBackend.service.ReviewService;
import com.example.E_learning_projectBackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final CourseRepository courseRepository;
    private final UserService userService;
    private final ModelMapper modelMapper;

    @Override
    public ReviewDTO createReview(ReviewRequestDTO reviewRequestDTO, Long studentId) {
        Course course = courseRepository.findById(reviewRequestDTO.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + reviewRequestDTO.getCourseId()));

        User student = userService.getEntityById(studentId);

        if (hasStudentReviewedCourse(studentId, reviewRequestDTO.getCourseId())) {
            throw new RuntimeException("Student has already reviewed this course");
        }

        Review review = Review.builder()
                .course(course)
                .student(student)
                .rating(reviewRequestDTO.getRating())
                .comment(reviewRequestDTO.getComment())
                .createdAt(LocalDateTime.now())
                .isVerifiedPurchase(true) // You might want to verify enrollment
                .build();

        Review savedReview = reviewRepository.save(review);
        return modelMapper.map(savedReview, ReviewDTO.class);
    }

    @Override
    public ReviewDTO getReviewById(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
        return modelMapper.map(review, ReviewDTO.class);
    }

    @Override
    public List<ReviewDTO> getReviewsByCourse(Long courseId) {
        return reviewRepository.findByCourseId(courseId)
                .stream()
                .map(review -> modelMapper.map(review, ReviewDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<ReviewDTO> getReviewsByStudent(Long studentId) {
        return reviewRepository.findByStudentId(studentId)
                .stream()
                .map(review -> modelMapper.map(review, ReviewDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public ReviewDTO updateReview(Long id, ReviewRequestDTO reviewRequestDTO) {
        Review existingReview = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));

        if (reviewRequestDTO.getRating() != null) {
            existingReview.setRating(reviewRequestDTO.getRating());
        }
        if (reviewRequestDTO.getComment() != null) {
            existingReview.setComment(reviewRequestDTO.getComment());
        }
        existingReview.setUpdatedAt(LocalDateTime.now());

        Review updatedReview = reviewRepository.save(existingReview);
        return modelMapper.map(updatedReview, ReviewDTO.class);
    }

    @Override
    public void deleteReview(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
        reviewRepository.delete(review);
    }

    @Override
    public Double getAverageRatingByCourse(Long courseId) {
        Double averageRating = reviewRepository.findAverageRatingByCourseId(courseId);
        return averageRating != null ? averageRating : 0.0;
    }

    @Override
    public boolean hasStudentReviewedCourse(Long studentId, Long courseId) {
        return reviewRepository.existsByCourseIdAndStudentId(courseId, studentId);
    }
}
