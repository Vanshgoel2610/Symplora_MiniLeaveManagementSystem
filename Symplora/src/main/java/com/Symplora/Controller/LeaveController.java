package com.Symplora.Controller;

import com.Symplora.Entity.LeaveRequest;
import com.Symplora.Entity.dto.LeaveRequestDto;
import com.Symplora.Service.LeaveRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/leave-requests")
@RequiredArgsConstructor
public class LeaveController {

    private final LeaveRequestService leaveRequestService;

    // Apply leave
    @PostMapping("/{empId}")
    public ResponseEntity<LeaveRequest> applyLeave(
            @PathVariable Long empId,
            @RequestBody LeaveRequest leaveRequest) {
        LeaveRequest saved = leaveRequestService.applyLeave(empId, leaveRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Approve leave
    @PutMapping("/{id}/approve")
    public ResponseEntity<LeaveRequestDto> approveLeave(@PathVariable Long id) {
        return ResponseEntity.ok(leaveRequestService.approveLeave(id));
    }

    // Reject leave
    @PutMapping("/{id}/reject")
    public ResponseEntity<LeaveRequestDto> rejectLeave(@PathVariable Long id) {
        return ResponseEntity.ok(leaveRequestService.rejectLeave(id));
    }

    // Get leave balance
    @GetMapping("/{empId}/balance")
    public ResponseEntity<Integer> getLeaveBalance(@PathVariable Long empId) {
        return ResponseEntity.ok(leaveRequestService.getLeaveBalance(empId));
    }
}