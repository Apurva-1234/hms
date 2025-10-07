package com.example.hms.controller;

import com.example.hms.model.User;
import com.example.hms.model.Role;
import com.example.hms.repository.RoleRepository;
import com.example.hms.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleRepository roleRepository;

    // Register: PATIENT role assigned automatically
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        Role patientRole = roleRepository.findByName("PATIENT");
        user.setRole(patientRole);

        User savedUser = userService.register(user);
        return ResponseEntity.ok(savedUser);
    }

    // Login: return role for frontend redirect
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginRequest) {
        String email = loginRequest.get("email");
        String password = loginRequest.get("password");

        User user = userService.authenticate(email, password);
        if (user == null) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        response.put("name", user.getName());
        response.put("role", user.getRole().getName());

        return ResponseEntity.ok(response);
    }
}
