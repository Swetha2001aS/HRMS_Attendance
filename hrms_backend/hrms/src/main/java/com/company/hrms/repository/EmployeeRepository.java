package com.company.hrms.repository;

import com.company.hrms.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByEmpCode(String empCode);

//    Arrays findByNameContainingIgnoreCase(String name);


    // Correct return type here
    List<Employee> findByNameContainingIgnoreCase(String name);

}
