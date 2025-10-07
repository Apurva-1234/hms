package com.example.hms.repository;

import com.example.hms.model.Appointment;
import com.example.hms.model.User;
import com.example.hms.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByDoctor(User doctor);

    List<Appointment> findByPatient(Patient patient);

    List<Appointment> findByAppointmentDateBetween(LocalDateTime start, LocalDateTime end);
}
