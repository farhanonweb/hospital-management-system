package com.SpringBootLearning.Works.hospitalManagement.repository;

import com.SpringBootLearning.Works.hospitalManagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}