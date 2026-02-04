package com.company.hrms.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class AttendanceDto {
    private LocalDate date;
    private LocalDateTime inTime;
    private LocalDateTime outTime;
    private Long workingMinutes;
    private String status;

}
