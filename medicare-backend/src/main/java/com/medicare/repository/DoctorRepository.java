package com.medicare.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.medicare.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    //By extending: JpaRepository<Doctor, Long> we automatically get operations such as:
    //save()
    //findAll()
    //findById()
    //existsById()
    //deleteById()

//    Meaning Spring Data JPA handles a lot of standard database operations for us.
//    Here: JpaRepository<Doctor, Long> means:
    /*
    Doctor
       ↓
    Entity we're managing

    Long
      ↓
    Datatype of Doctor's primary key
     */
}
