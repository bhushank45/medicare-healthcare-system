package com.medicare.repository;

import com.medicare.entity.DoctorProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<DoctorProfile, Long> {
    boolean existsByUserId(Long userId);
}
