package com.company.hrms.controller;

import com.company.hrms.entity.AttendanceDaily;
import com.company.hrms.entity.AttendancePunch;
import com.company.hrms.repository.AttendanceDailyRepository;
import com.company.hrms.service.AttendanceService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/attendance")
//@CrossOrigin(origins = "http://localhost:3000")
public class AttendanceController {
//    private final AttendanceDailyRepository repo;
//
//    public AttendanceController(AttendanceDailyRepository repo) {
//        this.repo = repo;
//    }
//
//
//    @GetMapping("/{empCode}")
//    public List<AttendanceDaily> get(
//            @PathVariable String empCode,
//            @RequestParam LocalDate from,
//            @RequestParam LocalDate to) {
//
//        return repo.findByEmpCodeAndAttendanceDateBetween(empCode, from, to);
//    }


    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    // Get all today's attendance
//    @GetMapping("/today")
//    public List<AttendanceDaily> getTodayAttendance() {
//        return service.getAttendanceToday();
//    }

    // Search attendance by employee name (all dates)
    @GetMapping("/search")
    public List<AttendanceDaily> getAttendanceByName(@RequestParam String name) {
        return service.getAttendanceByName(name);
    }

    // Search by employee code (all dates)
    @GetMapping("/employee/{empCode}")
    public List<AttendanceDaily> getByEmpCode(@PathVariable String empCode) {
        return service.getAttendanceByEmpCode(empCode);
    }

    @GetMapping("/punches")
    public List<AttendancePunch> getAllAttendancePunches() {
        return service.getAllAttendancePunches();
    }


}
