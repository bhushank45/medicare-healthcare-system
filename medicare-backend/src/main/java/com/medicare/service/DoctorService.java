package com.medicare.service;

import com.medicare.dto.DoctorProfileRequest;
import com.medicare.entity.DoctorProfile;
import com.medicare.exception.DoctorNotFoundException;
import com.medicare.repository.DoctorRepository;
import com.medicare.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;

    //Constructor Injection no @AutoWired
    public DoctorService(DoctorRepository doctorRepository, UserRepository userRepository) {
        this.userRepository = userRepository;
        this.doctorRepository = doctorRepository;
    }

    //Save the new doctor data
    public DoctorProfile createDoctor(DoctorProfileRequest request) {
        User user = findUser
    }

    //Fetch all Doctors from the database
    public List<DoctorProfile> getAllDoctors() {

        return doctorRepository.findAll();
    }

    public DoctorProfile getDoctorById(Long id) {

        return findDoctorById(id);
    }

    //Update the Doctor details in Database
    public DoctorProfile updateDoctor(Long id, DoctorProfile doctorProfileDetails) {
        DoctorProfile existingDoctorProfile = findDoctorById(id);

        existingDoctorProfile.setSpecialization(doctorProfileDetails.getSpecialization());
        existingDoctorProfile.setExperienceYears(doctorProfileDetails.getExperienceYears());
        existingDoctorProfile.setConsultationFee(doctorProfileDetails.getConsultationFee());
        existingDoctorProfile.setPhotoUrl(doctorProfileDetails.getPhotoUrl());

        return doctorRepository.save(existingDoctorProfile);

    }

    public void deleteDoctor(Long id) {
        DoctorProfile doctorProfile = findDoctorById(id);
        doctorRepository.delete(doctorProfile);
    }

    private DoctorProfile findDoctorById(Long id) {
        return doctorRepository.findById(id).orElseThrow(() -> new DoctorNotFoundException("Doctor not found with id: " + id));
    }

}
