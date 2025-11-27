package com.SpringBootLearning.Works.hospitalManagement.repository;

import com.SpringBootLearning.Works.hospitalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}