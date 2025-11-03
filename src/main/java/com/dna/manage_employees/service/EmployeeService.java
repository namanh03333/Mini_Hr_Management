package com.dna.manage_employees.service;

import com.dna.manage_employees.dto.EmployeeMapper;
import com.dna.manage_employees.dto.EmployeeRequestDTO;
import com.dna.manage_employees.dto.EmployeeResponseDTO;
import com.dna.manage_employees.entities.Department;
import com.dna.manage_employees.entities.Employee;
import com.dna.manage_employees.repository.DepartmentRepository;
import com.dna.manage_employees.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final DepartmentRepository departmentRepository ;

    public EmployeeService(
            EmployeeRepository employeeRepository, EmployeeMapper employeeMapper, DepartmentRepository departmentRepository
    ){
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
        this.departmentRepository = departmentRepository;
    }
    //Get
    public List<EmployeeResponseDTO> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(EmployeeMapper::toDTO)
                .toList();
    }
    //Create
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto) {
        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        Employee employee = EmployeeMapper.toEntity(dto, department);
        employeeRepository.save(employee);
        return EmployeeMapper.toDTO(employee);
    }
    //Update
    public EmployeeResponseDTO updateEmployee(UUID id, EmployeeRequestDTO dto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setName(dto.getName());
        employee.setAge(dto.getAge());
        employee.setDateOfBirth(dto.getDateOfBirth());
        employee.setEmail(dto.getEmail());
        employee.setSalary(dto.getSalary());

        Employee updated =  employeeRepository.save(employee);
        return EmployeeMapper.toDTO(updated);

    }
    //Delete
    public void deleteEmployee(UUID id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        employeeRepository.delete(employee);
    }
}
