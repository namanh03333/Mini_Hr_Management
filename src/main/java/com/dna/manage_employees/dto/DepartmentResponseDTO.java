package com.dna.manage_employees.dto;

import lombok.*;

import java.sql.Timestamp;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentResponseDTO {
    private UUID id;
    private String departmentName;
    private String description;
    private Timestamp createdAt;
}
