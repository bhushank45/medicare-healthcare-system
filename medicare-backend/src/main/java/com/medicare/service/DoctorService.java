package com.medicare.service;

import com.medicare.dto.DoctorProfileRequest;
import com.medicare.entity.DoctorProfile;
import com.medicare.entity.Role;
import com.medicare.entity.User;
import com.medicare.exception.DoctorNotFoundException;
import com.medicare.exception.UserNotFoundException;
import com.medicare.repository.DoctorRepository;
import com.medicare.repository.UserRepository;
import org.springframework.stereotype.Service;

import javax.print.Doc;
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
        User user = findUserById(request.getUserId());

        if(user.getRole() != Role.DOCTOR) {
            throw new IllegalArgumentException("Doctor profile can only be created for a DOCTOR user");
        }
        if(doctorRepository.existsByUserId(user.getId())){
            throw new IllegalArgumentException("Doctor profile already exist for this user");
        }
        DoctorProfile doctor = new DoctorProfile();
        doctor.setUser(user);
        doctor.setSpecialization(request.getSpecialization());
        doctor.setConsultationFee(request.getConsultationFee());
        doctor.setExperienceYears(request.getExperienceYears());
        doctor.setPhotoUrl(request.getPhotoUrl());

        return doctorRepository.save(doctor);
    }

    //Fetch all Doctors from the database
    public List<DoctorProfile> getAllDoctors() {

        return doctorRepository.findAll();
    }

    public DoctorProfile getDoctorById(Long id) {

        return findDoctorById(id);
    }

    //Update the Doctor details in Database
    public DoctorProfile updateDoctor(Long id, DoctorProfileRequest request) {
        DoctorProfile existingDoctorProfile = findDoctorById(id);

        existingDoctorProfile.setSpecialization(request.getSpecialization());
        existingDoctorProfile.setExperienceYears(request.getExperienceYears());
        existingDoctorProfile.setConsultationFee(request.getConsultationFee());
        existingDoctorProfile.setPhotoUrl(request.getPhotoUrl());

        return doctorRepository.save(existingDoctorProfile);

    }

    public void deleteDoctor(Long id) {
        DoctorProfile doctorProfile = findDoctorById(id);
        doctorRepository.delete(doctorProfile);
    }

    private DoctorProfile findDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with id: " + id));
    }

    private User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(()->new UserNotFoundException("User not found with id: " + id));
    }

}
