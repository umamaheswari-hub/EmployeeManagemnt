package com.example.employeemanagementsystem.controller;

import com.example.employeemanagementsystem.model.Employee;
import com.example.employeemanagementsystem.model.EmployeeDTO;
import com.example.employeemanagementsystem.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;



@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
// create employee

    @PostMapping("/addemployee")
    public ResponseEntity<EmployeeDTO> createEmployee(@Valid @RequestBody EmployeeDTO employeeDTO){
        EmployeeDTO saveemployee =employeeService.createEmployee(employeeDTO);
        return new ResponseEntity<>(saveemployee, HttpStatus.CREATED);
    }
    // get employee by id
    @GetMapping("{id}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable int id){
        EmployeeDTO employeeDTO=employeeService.getEmployeeById(id);
        return new ResponseEntity<>(employeeDTO,HttpStatus.OK);
    }

    //get all employess

    @GetMapping("/all")
    public ResponseEntity<List<EmployeeDTO>> getAllEmployee(){
        List<EmployeeDTO> employees=employeeService.getAllEmployee();
        return new ResponseEntity<>(employees,HttpStatus.OK);
    }

// update given by id

    @PutMapping("/update/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable int id,@RequestBody EmployeeDTO employeeDTO){
        EmployeeDTO updateemploye=employeeService.updateEmployee(id,employeeDTO);
        return new ResponseEntity<>(updateemploye,HttpStatus.OK);
    }
// delete by given id

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmpid(@PathVariable int id){
        employeeService.deleteEmployeeId(id);
        return new ResponseEntity<>("Deleted Successfully",HttpStatus.OK);
    }
}
