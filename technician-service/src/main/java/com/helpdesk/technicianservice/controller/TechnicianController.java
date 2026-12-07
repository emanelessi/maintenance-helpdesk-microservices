package com.helpdesk.technicianservice.controller;

import com.helpdesk.technicianservice.entity.Technician;
import com.helpdesk.technicianservice.repository.TechnicianRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/technicians")
public class TechnicianController {

    private final TechnicianRepository technicianRepository;

    public TechnicianController(TechnicianRepository technicianRepository) {
        this.technicianRepository = technicianRepository;
    }

    // Create a new technician
    @PostMapping
    public Technician createTechnician(@RequestBody Technician technician) {
        return technicianRepository.save(technician);
    }

    // Read all technicians
    @GetMapping
    public List<Technician> getAllTechnicians() {
        return technicianRepository.findAll();
    }

    // Read a technician by ID
    @GetMapping("/{id}")
    public Technician getTechnicianById(@PathVariable Long id) {
        return technicianRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Technician not found"));
    }
}