package com.company.hrms.controller;

import com.company.hrms.entity.Employee;
import com.company.hrms.entity.User;
import com.company.hrms.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
//@CrossOrigin(origins = "http://localhost:3000")
public class EmployeeController {


    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }

    // CREATE EMPLOYEE
    @PostMapping
    public Employee create(@RequestBody Employee employee) {
        return repository.save(employee);
    }

    // GET ALL EMPLOYEES
    @GetMapping
    public List<Employee> getAll() {
        return repository.findAll();
    }

    // GET EMPLOYEE BY CODE
    @GetMapping("/{empCode}")
    public Employee getByEmpCode(@PathVariable String empCode) {
        return repository.findByEmpCode(empCode)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }


}
