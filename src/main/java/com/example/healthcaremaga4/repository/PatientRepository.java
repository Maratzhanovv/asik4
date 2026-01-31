package com.example.healthcaremaga4.repository;

import com.example.healthcaremaga4.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
