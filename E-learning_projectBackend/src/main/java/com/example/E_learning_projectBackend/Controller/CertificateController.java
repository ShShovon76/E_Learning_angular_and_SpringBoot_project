package com.example.E_learning_projectBackend.Controller;

import com.example.E_learning_projectBackend.dto.CertificateDTO;
import com.example.E_learning_projectBackend.dto.CertificateGenerateDTO;
import com.example.E_learning_projectBackend.service.CertificateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/certificates")
@RequiredArgsConstructor
public class CertificateController {

    private final CertificateService certificateService;

    @GetMapping
    public ResponseEntity<List<CertificateDTO>> getAllCertificates() {
        // You might want to add pagination here
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CertificateDTO> getCertificateById(@PathVariable Long id) {
        CertificateDTO certificate = certificateService.getCertificateById(id);
        return ResponseEntity.ok(certificate);
    }

    @GetMapping("/certificate-id/{certificateId}")
    public ResponseEntity<CertificateDTO> getCertificateByCertificateId(@PathVariable String certificateId) {
        CertificateDTO certificate = certificateService.getCertificateByCertificateId(certificateId);
        return ResponseEntity.ok(certificate);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<CertificateDTO>> getCertificatesByStudent(@PathVariable Long studentId) {
        List<CertificateDTO> certificates = certificateService.getCertificatesByStudent(studentId);
        return ResponseEntity.ok(certificates);
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<CertificateDTO>> getCertificatesByCourse(@PathVariable Long courseId) {
        List<CertificateDTO> certificates = certificateService.getCertificatesByCourse(courseId);
        return ResponseEntity.ok(certificates);
    }

    @PostMapping
    public ResponseEntity<CertificateDTO> generateCertificate(@RequestBody CertificateGenerateDTO certificateGenerateDTO) {
        CertificateDTO certificate = certificateService.generateCertificate(certificateGenerateDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(certificate);
    }

    @GetMapping("/check")
    public ResponseEntity<Boolean> hasCertificate(
            @RequestParam Long studentId,
            @RequestParam Long courseId) {
        boolean hasCertificate = certificateService.hasCertificate(studentId, courseId);
        return ResponseEntity.ok(hasCertificate);
    }
}