package com.company.hrms.entity;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance_punch")
@Data
public class AttendancePunch {
    @Id
    @GeneratedValue
    private Long id;

    private String empCode;
    private LocalDateTime punchTime;
    private String punchType;
    private String deviceId;
    private String source;


    @CreationTimestamp
    private LocalDateTime createdAt;
}
