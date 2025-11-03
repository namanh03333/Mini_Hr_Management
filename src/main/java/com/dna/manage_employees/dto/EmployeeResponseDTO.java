package com.dna.manage_employees.dto;

import lombok.*;

import java.sql.Timestamp;
import java.util.Date;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponseDTO {
    private UUID id;
    private String name;
    private int age;
    private Date dateOfBirth;
    private String email;
    private float salary;
    private Timestamp created;
    private String departmentName;
}
