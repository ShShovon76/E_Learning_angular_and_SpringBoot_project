package com.example.E_learning_projectBackend.service.impl;

import com.example.E_learning_projectBackend.dto.CertificateDTO;
import com.example.E_learning_projectBackend.dto.CertificateGenerateDTO;
import com.example.E_learning_projectBackend.entity.Certificate;
import com.example.E_learning_projectBackend.entity.Course;
import com.example.E_learning_projectBackend.entity.User;
import com.example.E_learning_projectBackend.repository.CertificateRepository;
import com.example.E_learning_projectBackend.repository.CourseRepository;
import com.example.E_learning_projectBackend.service.CertificateService;
import com.example.E_learning_projectBackend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CertificateServiceImpl implements CertificateService {

    private final CertificateRepository certificateRepository;
    private final CourseRepository courseRepository;
    private final UserService userService;
    private final ModelMapper modelMapper;

    @Override
    public CertificateDTO generateCertificate(CertificateGenerateDTO certificateGenerateDTO) {
        User student = userService.getEntityById(certificateGenerateDTO.getStudentId());
        Course course = courseRepository.findById(certificateGenerateDTO.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + certificateGenerateDTO.getCourseId()));

        if (hasCertificate(certificateGenerateDTO.getStudentId(), certificateGenerateDTO.getCourseId())) {
            throw new RuntimeException("Certificate already exists for this course and student");
        }

        Certificate certificate = Certificate.builder()
                .certificateId(UUID.randomUUID().toString())
                .student(student)
                .course(course)
                .studentName(student.getName())
                .courseName(course.getTitle())
                .instructorName(course.getInstructor().getName())
                .issueDate(LocalDateTime.now())
                .expiryDate(LocalDateTime.now().plusYears(2))
                .completionPercentage(100)
                .build();

        Certificate savedCertificate = certificateRepository.save(certificate);
        return modelMapper.map(savedCertificate, CertificateDTO.class);
    }

    @Override
    public CertificateDTO getCertificateById(Long id) {
        Certificate certificate = certificateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate not found with id: " + id));
        return modelMapper.map(certificate, CertificateDTO.class);
    }

    @Override
    public CertificateDTO getCertificateByCertificateId(String certificateId) {
        Certificate certificate = certificateRepository.findByCertificateId(certificateId)
                .orElseThrow(() -> new RuntimeException("Certificate not found with id: " + certificateId));
        return modelMapper.map(certificate, CertificateDTO.class);
    }

    @Override
    public List<CertificateDTO> getCertificatesByStudent(Long studentId) {
        return certificateRepository.findByStudentId(studentId)
                .stream()
                .map(certificate -> modelMapper.map(certificate, CertificateDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<CertificateDTO> getCertificatesByCourse(Long courseId) {
        return certificateRepository.findByCourseId(courseId)
                .stream()
                .map(certificate -> modelMapper.map(certificate, CertificateDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public boolean hasCertificate(Long studentId, Long courseId) {
        return certificateRepository.existsByStudentIdAndCourseId(studentId, courseId);
    }
}
