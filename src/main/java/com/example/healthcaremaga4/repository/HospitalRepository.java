package com.example.healthcaremaga4.repository;

import com.example.healthcaremaga4.entity.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HospitalRepository extends JpaRepository<Hospital, Long> {
}
