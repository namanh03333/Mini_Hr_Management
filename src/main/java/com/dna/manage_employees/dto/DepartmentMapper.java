package com.dna.manage_employees.dto;

import com.dna.manage_employees.entities.Department;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.Instant;

@Component
public class DepartmentMapper {

    public static Department toEntity(DepartmentRequestDTO dto) {
        Department department = new Department();
        department.setDepartmentName(dto.getDepartmentName());
        department.setDescription(dto.getDescription());
        department.setCreated_at(Timestamp.from(Instant.now()));
        return department;
    }

    public DepartmentResponseDTO toDTO(Department entity) {
        DepartmentResponseDTO dto = new DepartmentResponseDTO();
        dto.setId(entity.getId());
        dto.setDepartmentName(entity.getDepartmentName());
        dto.setDescription(entity.getDescription());
        dto.setCreatedAt(entity.getCreated_at());
        return dto;
    }
}
