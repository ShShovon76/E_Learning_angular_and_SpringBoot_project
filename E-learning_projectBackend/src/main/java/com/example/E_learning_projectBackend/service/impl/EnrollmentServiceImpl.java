package com.example.E_learning_projectBackend.service.impl;

import com.example.E_learning_projectBackend.dto.EnrollmentDTO;
import com.example.E_learning_projectBackend.entity.Course;
import com.example.E_learning_projectBackend.entity.Enrollment;
import com.example.E_learning_projectBackend.entity.eLessons;
import com.example.E_learning_projectBackend.entity.User;
import com.example.E_learning_projectBackend.enums.Role;
import com.example.E_learning_projectBackend.repository.EnrollmentRepository;
import com.example.E_learning_projectBackend.service.CourseService;
import com.example.E_learning_projectBackend.service.EnrollmentService;
import com.example.E_learning_projectBackend.service.LessonService;
import com.example.E_learning_projectBackend.service.UserService;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final UserService userService;
    private final CourseService courseService;
    private final LessonService lessonService;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public EnrollmentDTO enrollStudent(Long studentId, Long courseId) {
        User student = userService.getEntityById(studentId);
        Course course = courseService.getCourseEntityById(courseId);

        if (!student.getRole().equals(Role.STUDENT)) {
            throw new RuntimeException("Only students can enroll in courses");
        }

        if (isStudentEnrolled(studentId, courseId)) {
            throw new RuntimeException("Student is already enrolled in this course");
        }

        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .enrolledDate(LocalDateTime.now())
                .progress(0)
                .build();

        // Update course student count
        course.setStudents(course.getStudents() + 1);

        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);
        return modelMapper.map(savedEnrollment, EnrollmentDTO.class);
    }

    @Override
    public List<EnrollmentDTO> getAllEnrollments() {
        return enrollmentRepository.findAll()
                .stream()
                .map(enrollment -> modelMapper.map(enrollment, EnrollmentDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public EnrollmentDTO getEnrollmentById(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + id));
        return modelMapper.map(enrollment, EnrollmentDTO.class);
    }

    @Override
    @Transactional
    public void unenrollStudent(Long enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + enrollmentId));

        // Update course student count
        Course course = enrollment.getCourse();
        course.setStudents(Math.max(0, course.getStudents() - 1));

        enrollmentRepository.delete(enrollment);
    }

    @Override
    public List<EnrollmentDTO> getEnrollmentsByStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId)
                .stream()
                .map(enrollment -> modelMapper.map(enrollment, EnrollmentDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<EnrollmentDTO> getEnrollmentsByCourse(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId)
                .stream()
                .map(enrollment -> modelMapper.map(enrollment, EnrollmentDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public EnrollmentDTO updateProgress(Long enrollmentId, Long lessonId, boolean completed) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + enrollmentId));

        eLessons eLessons = lessonService.getLessonEntityById(lessonId);

        // Update completed lessons and progress
        // This is simplified - you might want to use LessonCompletion entity
        int totalLessons = enrollment.getCourse().getELessons().size();
        if (totalLessons > 0) {
            // Calculate progress based on completed lessons
            // This would need to be implemented with LessonCompletion tracking
        }

        Enrollment updatedEnrollment = enrollmentRepository.save(enrollment);
        return modelMapper.map(updatedEnrollment, EnrollmentDTO.class);
    }

    @Override
    public boolean isStudentEnrolled(Long studentId, Long courseId) {
        return enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId);
    }

    @Override
    public Integer getCourseProgress(Long enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found with id: " + enrollmentId));
        return enrollment.getProgress();
    }
}
