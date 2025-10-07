package com.healthbridge.controller;

import com.healthbridge.entity.Receptionist;
import com.healthbridge.service.ReceptionistService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/receptionist")
public class ReceptionistController {
    private final ReceptionistService service;
    public ReceptionistController(ReceptionistService service) { this.service = service; }

    @PostMapping("/add")
    public Receptionist addReceptionist(@RequestBody Receptionist receptionist) { return service.save(receptionist); }

    @GetMapping("/all")
    public List<Receptionist> getAllReceptionists() { return service.getAll(); }
}
