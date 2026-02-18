package com.example.E_learning_projectBackend.service.impl;

import com.example.E_learning_projectBackend.dto.CourseDTO;
import com.example.E_learning_projectBackend.dto.CourseRequestDTO;
import com.example.E_learning_projectBackend.entity.Course;
import com.example.E_learning_projectBackend.entity.User;
import com.example.E_learning_projectBackend.enums.Role;
import com.example.E_learning_projectBackend.repository.CourseRepository;
import com.example.E_learning_projectBackend.service.CourseService;
import com.example.E_learning_projectBackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final UserService userService;
    private final ModelMapper modelMapper;

    @Override
    public CourseDTO createCourse(CourseRequestDTO courseRequestDTO, Long instructorId) {
        User instructor = userService.getEntityById(instructorId);

        if (!instructor.getRole().equals(Role.INSTRUCTOR)) {
            throw new RuntimeException("Only instructors can create courses");
        }

        Course course = modelMapper.map(courseRequestDTO, Course.class);
        course.setInstructor(instructor);
        course.setCreatedDate(LocalDateTime.now());

        // Set default values
        if (course.getStudents() == null) {
            course.setStudents(0);
        }
        if (course.getRating() == null) {
            course.setRating(0.0);
        }
        if (course.getIsFeatured() == null) {
            course.setIsFeatured(false);
        }

        Course savedCourse = courseRepository.save(course);
        return modelMapper.map(savedCourse, CourseDTO.class);
    }

    @Override
    public List<CourseDTO> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(course -> modelMapper.map(course, CourseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public CourseDTO getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
        return modelMapper.map(course, CourseDTO.class);
    }

    @Override
    public CourseDTO updateCourse(Long id, CourseRequestDTO courseRequestDTO) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));

        // Update only non-null fields
        if (courseRequestDTO.getTitle() != null) {
            existingCourse.setTitle(courseRequestDTO.getTitle());
        }
        if (courseRequestDTO.getDescription() != null) {
            existingCourse.setDescription(courseRequestDTO.getDescription());
        }
        if (courseRequestDTO.getPrice() != null) {
            existingCourse.setPrice(courseRequestDTO.getPrice());
        }
        if (courseRequestDTO.getThumbnail() != null) {
            existingCourse.setThumbnail(courseRequestDTO.getThumbnail());
        }
        if (courseRequestDTO.getCategory() != null) {
            existingCourse.setCategory(courseRequestDTO.getCategory());
        }
        if (courseRequestDTO.getLevel() != null) {
            existingCourse.setLevel(courseRequestDTO.getLevel());
        }
        if (courseRequestDTO.getDuration() != null) {
            existingCourse.setDuration(courseRequestDTO.getDuration());
        }
        if (courseRequestDTO.getIsFeatured() != null) {
            existingCourse.setIsFeatured(courseRequestDTO.getIsFeatured());
        }
        if (courseRequestDTO.getRequirements() != null) {
            existingCourse.setRequirements(courseRequestDTO.getRequirements());
        }
        if (courseRequestDTO.getLearningObjectives() != null) {
            existingCourse.setLearningObjectives(courseRequestDTO.getLearningObjectives());
        }

        Course updatedCourse = courseRepository.save(existingCourse);
        return modelMapper.map(updatedCourse, CourseDTO.class);
    }

    @Override
    public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
        courseRepository.delete(course);
    }

    @Override
    public List<CourseDTO> getCoursesByInstructor(Long instructorId) {
        return courseRepository.findByInstructorId(instructorId)
                .stream()
                .map(course -> modelMapper.map(course, CourseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseDTO> getCoursesByCategory(String category) {
        return courseRepository.findByCategory(category)
                .stream()
                .map(course -> modelMapper.map(course, CourseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseDTO> getFeaturedCourses() {
        return courseRepository.findByIsFeaturedTrue()
                .stream()
                .map(course -> modelMapper.map(course, CourseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseDTO> searchCourses(String keyword) {
        return courseRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword)
                .stream()
                .map(course -> modelMapper.map(course, CourseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public CourseDTO updateCourseRating(Long courseId, Double newRating) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));

        course.setRating(newRating);
        Course updatedCourse = courseRepository.save(course);
        return modelMapper.map(updatedCourse, CourseDTO.class);
    }

    @Override
    public Course getCourseEntityById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
    }
}
