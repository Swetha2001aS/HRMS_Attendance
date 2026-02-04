package com.company.hrms.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PunchRequestDto {
    private String empCode;
    private LocalDateTime punchTime;
    private String punchType;
    private String deviceId;


}
