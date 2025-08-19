package com.Symplora.Controller;

import com.Symplora.Entity.Employee;
import com.Symplora.Entity.dto.EmployeeDto;
import com.Symplora.Service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeDto> addEmployee(@RequestBody Employee employee) {
        return employeeService.add(employee)
                .map(dto -> ResponseEntity.status(HttpStatus.CREATED).body(dto)) // EmployeeDto
                .orElse(ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .build()
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable Long id) {
        return employeeService.get(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .build()
                );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {
        try {
            employeeService.delete(id);
            return ResponseEntity.noContent().build();  // 204 No Content
        } catch(Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee Not Found");
        }
    }
}