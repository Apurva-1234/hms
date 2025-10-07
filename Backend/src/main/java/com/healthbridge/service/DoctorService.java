package com.healthbridge.service;

import com.healthbridge.entity.Doctor;
import com.healthbridge.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository repo;
    public DoctorService(DoctorRepository repo) { this.repo = repo; }

    public Doctor save(Doctor doctor) { return repo.save(doctor); }
    public List<Doctor> getAll() { return repo.findAll(); }
}
