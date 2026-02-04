package com.company.hrms.controller;

import com.company.hrms.dto.PunchRequestDto;
import com.company.hrms.entity.AttendancePunch;
import com.company.hrms.service.AttendanceService;
import com.company.hrms.service.PunchService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/punches")
//@CrossOrigin(origins = "http://localhost:3000")
public class PunchController {
    private final PunchService service;
    private final AttendanceService attendanceService; // inject this


    public PunchController(PunchService service, AttendanceService attendanceService) {
        this.service = service;
        this.attendanceService = attendanceService;
    }

//    @PostMapping
//    public Map<String, String> punch(@RequestBody PunchRequestDto dto) {
//        service.savePunch(dto);
//        return Map.of("status", "SUCCESS");
//    }

    @PostMapping
    public Map<String, String> punch(@RequestBody PunchRequestDto dto) {
        service.savePunch(dto);
        return Map.of("status", "SUCCESS");
    }

    // GET all today's punches
//    @GetMapping("/today")
//    public List<AttendancePunch> getTodayPunches() {
//        return service.getTodayPunches();
//    }

    @GetMapping("/today")
    public List<Map<String, Object>> getTodayAttendance() {
        return attendanceService.getTodayPunchesWithNames(LocalDate.now());
    }


}
