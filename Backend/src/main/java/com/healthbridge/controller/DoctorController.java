package com.healthbridge.controller;

import com.healthbridge.entity.Doctor;
import com.healthbridge.service.DoctorService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {
    private final DoctorService service;
    public DoctorController(DoctorService service) { this.service = service; }

    @PostMapping("/add")
    public Doctor addDoctor(@RequestBody Doctor doctor) { return service.save(doctor); }

    @GetMapping("/all")
    public List<Doctor> getAllDoctors() { return service.getAll(); }
}
