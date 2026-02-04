package com.company.hrms.service;

import com.company.hrms.entity.AttendanceDaily;
import com.company.hrms.entity.AttendancePunch;
import com.company.hrms.entity.Employee;
import com.company.hrms.repository.AttendanceDailyRepository;
import com.company.hrms.repository.AttendancePunchRepository;
import com.company.hrms.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AttendanceService {




    private final AttendanceDailyRepository dailyRepo;
    private final EmployeeRepository employeeRepo;
    private final AttendancePunchRepository punchRepo; // <-- add this


    public AttendanceService(AttendanceDailyRepository dailyRepo, EmployeeRepository employeeRepo, AttendancePunchRepository punchRepo) {
        this.dailyRepo = dailyRepo;
        this.employeeRepo = employeeRepo;
        this.punchRepo = punchRepo;
    }



    @Transactional
    public void calculate(LocalDate date) {
        // Placeholder for scheduler
        System.out.println("Calculating attendance for " + date);
    }

//    public List<AttendanceDaily> getAttendanceToday() {
//        LocalDate today = LocalDate.now();
//        return dailyRepo.findAll().stream()
//                .filter(a -> today.equals(a.getAttendanceDate()))
//                .collect(Collectors.toList());
//    }

    public List<AttendanceDaily> getAttendanceByName(String name) {
        List<String> empCodes = employeeRepo.findByNameContainingIgnoreCase(name)
                .stream()
                .map(Employee::getEmpCode)
                .collect(Collectors.toList());

        return dailyRepo.findAll().stream()
                .filter(a -> empCodes.contains(a.getEmpCode()))
                .collect(Collectors.toList());
    }

    public List<AttendanceDaily> getAttendanceByEmpCode(String empCode) {
        return dailyRepo.findAll().stream()
                .filter(a -> a.getEmpCode().equalsIgnoreCase(empCode))
                .collect(Collectors.toList());
    }

    public List<AttendancePunch> getAllAttendancePunches() {
        return punchRepo.findAllByOrderByIdAsc();
    }

    public List<AttendanceDaily> getAllAttendanceDaily() {
        return dailyRepo.findAllByOrderByIdAsc();
    }


    public List<Map<String, Object>> getTodayPunchesWithNames(LocalDate date) {
        List<AttendancePunch> punches = punchRepo.findAll().stream()
                .filter(p -> p.getPunchTime() != null && p.getPunchTime().toLocalDate().equals(date))
                .collect(Collectors.toList());


        Map<String, String> empMap = employeeRepo.findAll().stream()
                .collect(Collectors.toMap(Employee::getEmpCode, Employee::getName));

        // Group by employee
        Map<String, List<AttendancePunch>> grouped = punches.stream()
                .collect(Collectors.groupingBy(AttendancePunch::getEmpCode));

        List<Map<String, Object>> result = grouped.entrySet().stream().map(entry -> {
            String empCode = entry.getKey();
            List<AttendancePunch> empPunches = entry.getValue();

            LocalDateTime inTime = empPunches.stream()
                    .filter(p -> "IN".equalsIgnoreCase(p.getPunchType()))
                    .map(AttendancePunch::getPunchTime)
                    .min(LocalDateTime::compareTo)
                    .orElse(null);

            LocalDateTime outTime = empPunches.stream()
                    .filter(p -> "OUT".equalsIgnoreCase(p.getPunchType()))
                    .map(AttendancePunch::getPunchTime)
                    .max(LocalDateTime::compareTo)
                    .orElse(null);

            Map<String, Object> map = new HashMap<>();
            map.put("empCode", empCode);
            map.put("employeeName", empMap.getOrDefault(empCode, "-"));
            map.put("inTime", inTime);
            map.put("outTime", outTime);
            map.put("status", inTime != null ? "Present" : "Absent");

            return map;
        }).collect(Collectors.toList());

        return result;
    }

}
