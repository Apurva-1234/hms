package com.example.hms.controller;

import com.example.hms.model.Bill;
import com.example.hms.model.Patient;
import com.example.hms.service.BillingService;
import com.example.hms.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bills")
public class BillingController {

    @Autowired
    private BillingService billingService;

    @Autowired
    private PatientService patientService;

    @PostMapping
    public Bill createBill(@RequestBody Bill bill) {
        return billingService.createBill(bill);
    }

    @GetMapping("/{id}")
    public Bill getBill(@PathVariable Long id) {
        return billingService.getBillById(id);
    }

    @GetMapping("/patient/{patientId}")
    public List<Bill> getBillsByPatient(@PathVariable Long patientId) {
        Patient patient = patientService.getPatientById(patientId);
        return billingService.getBillsByPatient(patient);
    }

    @DeleteMapping("/{id}")
    public void deleteBill(@PathVariable Long id) {
        billingService.deleteBill(id);
    }
}
