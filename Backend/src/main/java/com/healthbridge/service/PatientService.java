package com.healthbridge.service;

import com.healthbridge.entity.Patient;
import com.healthbridge.repository.PatientRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientService {
    private final PatientRepository repo;
    public PatientService(PatientRepository repo) { this.repo = repo; }

    public Patient save(Patient patient) { return repo.save(patient); }
    public List<Patient> getAll() { return repo.findAll(); }
}
