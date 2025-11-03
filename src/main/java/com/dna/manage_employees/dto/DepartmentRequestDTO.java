package com.dna.manage_employees.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentRequestDTO {
    private String departmentName;
    private String description;
}
