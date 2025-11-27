package com.SpringBootLearning.Works.hospitalManagement.repository;

import com.SpringBootLearning.Works.hospitalManagement.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}