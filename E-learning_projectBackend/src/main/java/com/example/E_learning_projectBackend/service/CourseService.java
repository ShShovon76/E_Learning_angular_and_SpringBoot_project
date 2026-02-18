package com.example.E_learning_projectBackend.service;

import com.example.E_learning_projectBackend.dto.CourseDTO;
import com.example.E_learning_projectBackend.dto.CourseRequestDTO;
import com.example.E_learning_projectBackend.entity.Course;

import java.util.List;

public interface CourseService {
    CourseDTO createCourse(CourseRequestDTO courseRequestDTO, Long instructorId);
    List<CourseDTO> getAllCourses();
    CourseDTO getCourseById(Long id);
    CourseDTO updateCourse(Long id, CourseRequestDTO courseRequestDTO);
    void deleteCourse(Long id);
    List<CourseDTO> getCoursesByInstructor(Long instructorId);
    List<CourseDTO> getCoursesByCategory(String category);
    List<CourseDTO> getFeaturedCourses();
    List<CourseDTO> searchCourses(String keyword);
    CourseDTO updateCourseRating(Long courseId, Double newRating);

    // Add this method to get the entity
    Course getCourseEntityById(Long id);
}