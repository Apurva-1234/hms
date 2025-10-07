package com.example.hms.model;

import jakarta.persistence.*;

@Entity
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String medicineName;
    private String dosage;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private User patient;

    public Prescription() { }

    public Prescription(String medicineName, String dosage, User patient) {
        this.medicineName = medicineName;
        this.dosage = dosage;
        this.patient = patient;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMedicineName() { return medicineName; }
    public void setMedicineName(String medicineName) { this.medicineName = medicineName; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }

    public User getPatient() { return patient; }
    public void setPatient(User patient) { this.patient = patient; }
}
