package com.company.hrms.controller;

import com.company.hrms.entity.AttendanceDaily;
import com.company.hrms.service.AttendanceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/attendance")
public class AttendanceDailyController {

    private final AttendanceService service;

    public AttendanceDailyController(AttendanceService service) {
        this.service = service;
    }

    @GetMapping("/daily")
    public List<AttendanceDaily> getAllAttendanceDaily() {
        return service.getAllAttendanceDaily();
    }


}


