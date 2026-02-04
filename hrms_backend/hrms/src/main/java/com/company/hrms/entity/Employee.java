package com.company.hrms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Employee {


    @Id
    @GeneratedValue
    private Long id;

    @Column(unique = true)
    private String empCode;

    private String name;
    private String department;
    private String status;


}
