package com.dna.manage_employees.dto;

import com.dna.manage_employees.entities.Department;
import com.dna.manage_employees.entities.Employee;
import org.springframework.stereotype.Component;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.Instant;
@Component
public class EmployeeMapper {

    public static Employee toEntity(EmployeeRequestDTO dto, Department department) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setAge(dto.getAge());
        employee.setDateOfBirth((Date)dto.getDateOfBirth());
        employee.setEmail(dto.getEmail());
        employee.setSalary(dto.getSalary());
        employee.setCreated(Timestamp.from(Instant.now()));
        employee.setDepartment(department);
        return employee;
    }

    // Entity → DTO
    public static EmployeeResponseDTO toDTO(Employee employee) {
        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setAge(employee.getAge());
        dto.setDateOfBirth(employee.getDateOfBirth());
        dto.setEmail(employee.getEmail());
        dto.setSalary(employee.getSalary());
        dto.setCreated(employee.getCreated());
        dto.setDepartmentName(
                employee.getDepartment() != null ? employee.getDepartment().getDepartmentName() : null
        );
        return dto;
    }
}
