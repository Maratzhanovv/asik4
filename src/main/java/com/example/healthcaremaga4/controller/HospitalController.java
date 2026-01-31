package com.example.healthcaremaga4.controller;

import com.example.healthcaremaga4.entity.Hospital;
import com.example.healthcaremaga4.repository.HospitalRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hospitals")
public class HospitalController {

    private final HospitalRepository repo;

    public HospitalController(HospitalRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Hospital> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Hospital create(@RequestBody Hospital hospital) {
        return repo.save(hospital);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}

