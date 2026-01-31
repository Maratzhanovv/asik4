package com.example.healthcaremaga4.controller;

import com.example.healthcaremaga4.entity.MedicalProfessional;
import com.example.healthcaremaga4.repository.MedicalProfessionalRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class MedicalProfessionalController {

    private final MedicalProfessionalRepository repo;

    public MedicalProfessionalController(MedicalProfessionalRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<MedicalProfessional> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public MedicalProfessional create(@RequestBody MedicalProfessional doctor) {
        return repo.save(doctor);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
