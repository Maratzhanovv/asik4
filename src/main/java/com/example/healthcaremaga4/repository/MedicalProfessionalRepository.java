package com.example.healthcaremaga4.repository;

import com.example.healthcaremaga4.entity.MedicalProfessional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicalProfessionalRepository extends JpaRepository<MedicalProfessional, Long> {
}

