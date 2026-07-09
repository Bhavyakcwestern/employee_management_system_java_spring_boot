package com.bhavya.employee_management_system.service;

import com.bhavya.employee_management_system.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeService {
    //CRUD operations
    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);

    List<EmployeeDTO> getAllEmployees();

    EmployeeDTO getEmployeeById(Long id);

    EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO);

    void deleteEmployee(Long id);
}