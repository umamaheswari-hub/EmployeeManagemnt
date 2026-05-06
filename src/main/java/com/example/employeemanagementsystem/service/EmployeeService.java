package com.example.employeemanagementsystem.service;

import com.example.employeemanagementsystem.model.EmployeeDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public interface EmployeeService {

    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
    EmployeeDTO getEmployeeById(int empid);
    List<EmployeeDTO> getAllEmployee();
    EmployeeDTO updateEmployee(int empid,EmployeeDTO employeeDTO);
    void deleteEmployeeId(int empid);

}
