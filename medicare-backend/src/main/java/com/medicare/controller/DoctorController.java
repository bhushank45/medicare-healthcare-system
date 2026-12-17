package com.medicare.controller;

import com.medicare.dto.DoctorProfileRequest;
import com.medicare.entity.DoctorProfile;
import com.medicare.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping
    public ResponseEntity<DoctorProfile> createDoctor(@Valid @RequestBody DoctorProfileRequest request) {
        DoctorProfile savedDoctorProfile = doctorService.createDoctor(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDoctorProfile);
    }

    @GetMapping
    public ResponseEntity<List<DoctorProfile>> getAllDoctors() {
        List<DoctorProfile> doctorProfiles = doctorService.getAllDoctors();
        return ResponseEntity.ok(doctorProfiles);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorProfile> getDoctorById(@PathVariable Long id) {
        DoctorProfile doctorProfile = doctorService.getDoctorById(id);
        return ResponseEntity.ok(doctorProfile);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorProfile> updateDoctor(@PathVariable Long id, @Valid @RequestBody DoctorProfileRequest request) {
        DoctorProfile updatedDoctorProfile = doctorService.updateDoctor(id, request);
        return ResponseEntity.ok(updatedDoctorProfile);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }
}
