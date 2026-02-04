package com.company.hrms.scheduler;

import com.company.hrms.service.AttendanceService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class AttendanceScheduler {
    private final AttendanceService service;

    public AttendanceScheduler(AttendanceService service) {
        this.service = service;
    }

    @Scheduled(cron = "0 0 0 * * ?") // every day at midnight
    public void processTodayAttendance() {
        service.calculate(LocalDate.now());
    }
}
