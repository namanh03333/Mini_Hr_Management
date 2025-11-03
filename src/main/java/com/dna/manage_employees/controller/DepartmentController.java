package com.dna.manage_employees.controller;

import com.dna.manage_employees.dto.DepartmentRequestDTO;
import com.dna.manage_employees.dto.DepartmentResponseDTO;
import com.dna.manage_employees.entities.Department;
import com.dna.manage_employees.service.DepartmentService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }
    @GetMapping("/get_all_department")
    @Operation(summary = "Get all departments")
    public ResponseEntity<List<DepartmentResponseDTO>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @PostMapping("/add_department")
    @Operation(summary = "Create a new department")
    public ResponseEntity<DepartmentResponseDTO> addDepartment(@RequestBody DepartmentRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(departmentService.createDepartment(dto));

    }

    @PutMapping("/update_department/{id}")
    @Operation(summary = "Update by id")
    public ResponseEntity<DepartmentResponseDTO> updateDepartment(@PathVariable UUID id, @RequestBody DepartmentRequestDTO dto){
        return ResponseEntity.ok(departmentService.updateDepartment(id,dto));
    }

    @DeleteMapping("/delete_department/{id}")
    @Operation(summary = "Delete department by ID")
    public ResponseEntity<Void> deleteDepartment(@PathVariable UUID id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }




}
