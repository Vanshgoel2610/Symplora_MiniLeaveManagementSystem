package com.Symplora.Entity.dto;

import lombok.*;

import java.time.LocalDate;

@Data
public class LeaveRequestDto {
    private String status;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long employeeId;
    private String employeeName;
}