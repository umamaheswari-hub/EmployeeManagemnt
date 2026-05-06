package com.example.employeemanagementsystem.service;

import com.example.employeemanagementsystem.exception.ResourceNotFoundException;
import com.example.employeemanagementsystem.mapper.EmployeeMapper;
import com.example.employeemanagementsystem.model.Employee;
import com.example.employeemanagementsystem.model.EmployeeDTO;
import com.example.employeemanagementsystem.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeImplementedservice implements EmployeeService{

    @Autowired
    private EmployeeRepo employeeRepo;

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        Employee employee= EmployeeMapper.maptoEmployee(employeeDTO);
        Employee createemployee=employeeRepo.save(employee);
        return EmployeeMapper.maptoEmployeeDTO(createemployee);
    }

    @Override
    public EmployeeDTO getEmployeeById(int empid) {

        Employee employee=employeeRepo.findById(empid).orElseThrow(()->
                new ResourceNotFoundException("given id is not found"));

        return EmployeeMapper.maptoEmployeeDTO(employee);
    }

    @Override
    public List<EmployeeDTO> getAllEmployee() {
        List<Employee> employees=employeeRepo.findAll();
        return employees.stream().map((employee) -> EmployeeMapper.maptoEmployeeDTO(employee)).collect(Collectors.toList());
    }

    @Override
    public EmployeeDTO updateEmployee(int empid,EmployeeDTO employeeDTO) {
        Employee employee=employeeRepo.findById(empid).orElseThrow(()-> new ResourceNotFoundException("Employee in not exixt with given id"+empid));

        employee.setFirstName(employeeDTO.getFirstName());
        employee.setLastName(employeeDTO.getLastName());
        employee.setEmail(employeeDTO.getEmail());

        Employee updateemployee=employeeRepo.save(employee);

        return EmployeeMapper.maptoEmployeeDTO(updateemployee);
    }

    @Override
    public void deleteEmployeeId(int empid) {
        Employee employee=employeeRepo.findById(empid).orElseThrow(()-> new ResourceNotFoundException("given id is not found"));
        employeeRepo.deleteById(empid);
    }
}
