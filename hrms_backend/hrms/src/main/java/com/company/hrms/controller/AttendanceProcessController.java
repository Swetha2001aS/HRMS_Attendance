package com.company.hrms.controller;

import com.company.hrms.service.AttendanceService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/attendance")
//@CrossOrigin(origins = "http://localhost:3000")
public class AttendanceProcessController {
    private final AttendanceService service;

    public AttendanceProcessController(AttendanceService service) {
        this.service = service;
    }

    @PostMapping("/process-today")
    public Map<String, String> processToday() {
        service.calculate(LocalDate.now());
        return Map.of("status", "SUCCESS", "message", "Attendance processed for today");
    }
}
