package com.healthbridge.controller;

import com.healthbridge.entity.Admin;
import com.healthbridge.service.AdminService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final AdminService service;
    public AdminController(AdminService service) { this.service = service; }

    @PostMapping("/add")
    public Admin addAdmin(@RequestBody Admin admin) { return service.save(admin); }

    @GetMapping("/all")
    public List<Admin> getAllAdmins() { return service.getAll(); }
}
