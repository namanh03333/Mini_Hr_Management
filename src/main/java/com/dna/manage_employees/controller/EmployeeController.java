package com.dna.manage_employees.controller;

import com.dna.manage_employees.dto.EmployeeRequestDTO;
import com.dna.manage_employees.dto.EmployeeResponseDTO;
import com.dna.manage_employees.entities.Employee;
import com.dna.manage_employees.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }
    @GetMapping("/get_all_employee")
    @Operation(summary = "Get all department")
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployee(){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @PostMapping("/add_employee")
    @Operation(summary = "Create a new employee")
    public EmployeeResponseDTO createEmployee(@RequestBody EmployeeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createEmployee(dto)).getBody();

    }
    @PutMapping("/update_employee/{id}")
    @Operation(summary = "Update employee by id")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(@PathVariable UUID id, @RequestBody EmployeeRequestDTO dto) {
        return  ResponseEntity.ok(employeeService.updateEmployee(id, dto));
    }
    @DeleteMapping("/delete_employee/{id}")
    @Operation(summary = "Delete employee by id")
    public ResponseEntity<Void> deleteEmployee(@PathVariable UUID id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }





}
