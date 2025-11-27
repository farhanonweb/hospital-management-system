package com.SpringBootLearning.Works.hospitalManagement.repository;

import com.SpringBootLearning.Works.hospitalManagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}