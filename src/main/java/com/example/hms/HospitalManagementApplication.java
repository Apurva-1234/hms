package com.example.hms;
import com.example.hms.repository.RoleRepository;
import com.example.hms.model.Role;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
@SpringBootApplication
public class HospitalManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(HospitalManagementApplication.class, args);
        System.out.println("🏥 Hospital Management System started successfully...");
    }
    
    
    @Bean
    CommandLineRunner seedRoles(RoleRepository roleRepository) {
        return args -> {
            if(roleRepository.findByName("PATIENT") == null) roleRepository.save(new Role("PATIENT"));
            if(roleRepository.findByName("DOCTOR") == null) roleRepository.save(new Role("DOCTOR"));
            if(roleRepository.findByName("ADMIN") == null) roleRepository.save(new Role("ADMIN"));
        };
    }
    
}

