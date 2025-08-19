package com.Symplora.Service;

import com.Symplora.Entity.Employee;
import com.Symplora.Entity.dto.EmployeeDto;
import com.Symplora.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public Optional<EmployeeDto> add(Employee emp) {
        try {
            Employee employee = employeeRepository.save(emp);
            return Optional.of(convertToEmployeeDto(employee));
        } catch(Exception e) {
            System.out.println(e.getMessage());
            return Optional.empty();
        }
    }

    public Optional<Employee> get(Long id) {
        return employeeRepository.findById(id);
    }

    public void delete(Long empId) throws Exception {
        try {
            employeeRepository.deleteById(empId);
        } catch(Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    private EmployeeDto convertToEmployeeDto(Employee employee) {
//        return EmployeeDto.builder()
//                .name(employee.getName())
//                .email(employee.getEmail())
//                .department(employee.getDepartment())
//                .joiningDate(employee.getJoiningDate())
//                .leaveTotal(employee.getLeaveTotal())
//                .build();
        return modelMapper.map(employee, EmployeeDto.class);
    }
}