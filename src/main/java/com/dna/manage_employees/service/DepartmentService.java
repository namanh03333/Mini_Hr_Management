package com.dna.manage_employees.service;

import com.dna.manage_employees.dto.DepartmentMapper;
import com.dna.manage_employees.dto.DepartmentRequestDTO;
import com.dna.manage_employees.dto.DepartmentResponseDTO;
import com.dna.manage_employees.entities.Department;
import com.dna.manage_employees.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DepartmentService {

    private DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    public DepartmentService(DepartmentRepository departmentRepository, DepartmentMapper departmentMapper) {
        this.departmentRepository = departmentRepository;
        this.departmentMapper = departmentMapper;
    }
    //create
    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO dto) {
        Department department = departmentMapper.toEntity(dto);
        Department savedDepartment = departmentRepository.save(department);

        return   departmentMapper.toDTO(savedDepartment);
    }
    //get
    public List<DepartmentResponseDTO> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(departmentMapper::toDTO)
                .toList();
    }
    //update
    public DepartmentResponseDTO updateDepartment(UUID id,DepartmentRequestDTO dto) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Department Not Found"));

        department.setDepartmentName(dto.getDepartmentName());
        department.setDescription(dto.getDescription());

        Department updated = departmentRepository.save(department);
        return departmentMapper.toDTO(updated);
    }
    //delete
    public void deleteDepartment(UUID id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
        departmentRepository.delete(department);
    }


}
