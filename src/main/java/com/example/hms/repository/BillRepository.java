package com.example.hms.repository;

import com.example.hms.model.Bill;
import com.example.hms.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BillRepository extends JpaRepository<Bill, Long> {

    List<Bill> findByPatient(Patient patient);
}
