package com.example.E_learning_projectBackend.service;

import com.example.E_learning_projectBackend.dto.CertificateDTO;
import com.example.E_learning_projectBackend.dto.CertificateGenerateDTO;

import java.util.List;

public interface CertificateService {
    CertificateDTO generateCertificate(CertificateGenerateDTO certificateGenerateDTO);
    CertificateDTO getCertificateById(Long id);
    CertificateDTO getCertificateByCertificateId(String certificateId);
    List<CertificateDTO> getCertificatesByStudent(Long studentId);
    List<CertificateDTO> getCertificatesByCourse(Long courseId);
    boolean hasCertificate(Long studentId, Long courseId);
}
