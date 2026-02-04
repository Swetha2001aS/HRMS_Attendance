package com.company.hrms.service;


import com.company.hrms.dto.PunchRequestDto;
import com.company.hrms.entity.AttendancePunch;
import com.company.hrms.repository.AttendancePunchRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PunchService {
//    private final AttendancePunchRepository repo;
//
//    public PunchService(AttendancePunchRepository repo) {
//        this.repo = repo;
//    }
//
//    @Transactional
//    public void savePunch(PunchRequestDto dto) {
//
//        if (repo.existsByEmpCodeAndPunchTime(
//                dto.getEmpCode(), dto.getPunchTime()))
//            return;
//
//        AttendancePunch punch = new AttendancePunch();
//        punch.setEmpCode(dto.getEmpCode());
//        punch.setPunchTime(dto.getPunchTime());
//        punch.setPunchType(dto.getPunchType());
//        punch.setDeviceId(dto.getDeviceId());
//        punch.setSource("API");
//
//        repo.save(punch);
//    }





    private final AttendancePunchRepository repository;

    public PunchService(AttendancePunchRepository repository) {
        this.repository = repository;
    }

    // Save a new punch
    public void savePunch(PunchRequestDto dto) {
        AttendancePunch punch = new AttendancePunch();
        punch.setEmpCode(dto.getEmpCode());
        punch.setPunchType(dto.getPunchType());
        punch.setDeviceId(dto.getDeviceId());
        punch.setPunchTime(dto.getPunchTime()); // make sure this is not null
        repository.save(punch);
    }

    // Fetch today's punches safely
    public List<AttendancePunch> getTodayPunches() {
        LocalDate today = LocalDate.now();
        return repository.findAll().stream()
                .filter(p -> p.getPunchTime() != null && p.getPunchTime().toLocalDate().equals(today))
                .collect(Collectors.toList());
    }
}
