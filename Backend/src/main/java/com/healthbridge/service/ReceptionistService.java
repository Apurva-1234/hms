package com.healthbridge.service;

import com.healthbridge.entity.Receptionist;
import com.healthbridge.repository.ReceptionistRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReceptionistService {
    private final ReceptionistRepository repo;
    public ReceptionistService(ReceptionistRepository repo) { this.repo = repo; }

    public Receptionist save(Receptionist receptionist) { return repo.save(receptionist); }
    public List<Receptionist> getAll() { return repo.findAll(); }
}
