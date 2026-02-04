package com.company.hrms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance_daily")
@Data

public class AttendanceDaily {



    @Id
    @GeneratedValue
    private Long id;

    private String empCode;
    private LocalDate attendanceDate;
    private LocalDateTime inTime;
    private LocalDateTime outTime;
    private Long workingMinutes;
    private String status;
}
