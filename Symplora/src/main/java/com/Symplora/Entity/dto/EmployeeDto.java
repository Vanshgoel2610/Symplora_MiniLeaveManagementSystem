package com.Symplora.Entity.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeDto {
    @NonNull
    private String name;
    private String email;
    private String department;
    private LocalDateTime joiningDate;
    private int leaveTotal;
}
