package com.bhanu.project.hospitalManagement.repository;

import com.bhanu.project.hospitalManagement.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}