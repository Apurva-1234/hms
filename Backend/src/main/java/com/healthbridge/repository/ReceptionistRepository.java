package com.healthbridge.repository;

import com.healthbridge.entity.Receptionist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReceptionistRepository extends JpaRepository<Receptionist, Long> {
    Receptionist findByUsername(String username);
}
