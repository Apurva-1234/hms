package com.example.hms.service;

import com.example.hms.exception.ResourceNotFoundException;
import com.example.hms.model.Bill;
import com.example.hms.model.Patient;
import com.example.hms.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillingService {

    @Autowired
    private BillRepository billRepository;

    public Bill createBill(Bill bill) {
        return billRepository.save(bill);
    }

    public Bill getBillById(Long id) {
        return billRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found with id " + id));
    }

    public List<Bill> getBillsByPatient(Patient patient) {
        return billRepository.findByPatient(patient);
    }

    public void deleteBill(Long id) {
        Bill billRepositoryObj = getBillById(id);
        billRepository.delete(billRepositoryObj);
    }
}
