package com.Symplora.Service;

import com.Symplora.Entity.Employee;
import com.Symplora.Entity.LeaveRequest;
import com.Symplora.Entity.dto.LeaveRequestDto;
import com.Symplora.Entity.type.LeaveStatus;
import com.Symplora.Repository.EmployeeRepository;
import com.Symplora.Repository.LeaveRequestRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveRequestService {
    private final ModelMapper modelMapper;
    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;

    public LeaveRequest applyLeave(Long empId, LeaveRequest req) {
        Employee emp = employeeRepository.findById(empId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found"));

        if (req.getStartDate().isBefore(emp.getJoiningDate())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Leave cannot be before joining date");
        }
        if (req.getEndDate().isBefore(req.getStartDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid leave dates");
        }

        long days = ChronoUnit.DAYS.between(req.getStartDate(), req.getEndDate()) + 1;
        if (days > emp.getLeaveTotal()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Not enough leave balance");
        }

        List<LeaveRequest> overlapping = leaveRequestRepository.findOverlappingRequests (
                empId, req.getStartDate(), req.getEndDate()
        );

        if (!overlapping.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Leave request overlaps with an existing request.");
        }

        req.setEmployee(emp);
        req.setStatus(LeaveStatus.PENDING);
        return leaveRequestRepository.save(req);
    }

    public LeaveRequestDto approveLeave(Long leaveId) {
        LeaveRequest leave = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        var employee = leave.getEmployee();
        long days = ChronoUnit.DAYS.between(leave.getStartDate(), leave.getEndDate()) + 1;
        employee.setLeaveTotal(employee.getLeaveTotal() - (int) days);

        leave.setStatus(LeaveStatus.APPROVED);
        employeeRepository.save(employee);
        leaveRequestRepository.save(leave);
        return convertToLeaveRequestDto(leave);
    }

    // Reject leave
    public LeaveRequestDto rejectLeave(Long leaveId) {
        LeaveRequest leave = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Leave request not found"));

        leave.setStatus(LeaveStatus.REJECTED);
        leaveRequestRepository.save(leave);
        return convertToLeaveRequestDto(leave);
    }

    // Get leave balance
    public int getLeaveBalance(Long empId) {
        Employee employee = employeeRepository.findById(empId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
        return employee.getLeaveTotal();
    }

    public LeaveRequestDto convertToLeaveRequestDto(LeaveRequest lr) {
        return modelMapper.map(lr, LeaveRequestDto.class);
    }
}