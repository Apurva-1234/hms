package com.healthbridge.service;

import com.healthbridge.entity.Admin;
import com.healthbridge.repository.AdminRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminService {
    private final AdminRepository repo;
    public AdminService(AdminRepository repo) { this.repo = repo; }

    public Admin save(Admin admin) { return repo.save(admin); }
    public List<Admin> getAll() { return repo.findAll(); }
}
