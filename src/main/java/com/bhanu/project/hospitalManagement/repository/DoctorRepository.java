package com.bhanu.project.hospitalManagement.repository;

import com.bhanu.project.hospitalManagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}