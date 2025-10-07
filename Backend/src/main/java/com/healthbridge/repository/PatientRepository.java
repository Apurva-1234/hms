// package com.learning.emp_mgm.Repository;

// import java.util.List;

// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.stereotype.Repository;
// import com.learning.emp_mgm.Entity.Employee;

// @Repository
// public interface EmployeeRepository extends JpaRepository<Employee,String>{ 
//     @Query(value = "SELECT emp_code FROM employee ORDER BY emp_code DESC LIMIT 1", nativeQuery = true)
//     String findLastEmpCode();
//     List<Employee> findByActiveTrue();
//     List<Employee> findByActiveFalse();
//     boolean existsByEmail(String email);
//     boolean existsByPhone(String phone);


// }

package com.healthbridge.repository;
import com.healthbridge.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Patient findByUsername(String username);
}
