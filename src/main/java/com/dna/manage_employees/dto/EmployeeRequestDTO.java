package com.dna.manage_employees.dto;

import lombok.*;

import java.sql.Date;
import java.util.UUID;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeRequestDTO {
    private String name;
    private int age;
    private Date dateOfBirth;
    private String email;
    private float salary;
    private UUID departmentId;
}
