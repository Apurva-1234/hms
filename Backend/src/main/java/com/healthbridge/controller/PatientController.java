package com.healthbridge.controller;

import com.healthbridge.entity.Patient;
import com.healthbridge.service.PatientService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patient")
public class PatientController {
    private final PatientService service;
    public PatientController(PatientService service) { this.service = service; }

    @PostMapping("/add")
    public Patient addPatient(@RequestBody Patient patient) { return service.save(patient); }

    @GetMapping("/all")
    public List<Patient> getAllPatients() { return service.getAll(); }
}
