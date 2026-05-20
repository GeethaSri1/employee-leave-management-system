package com.example.employee_leave_management_system.controller;


import com.example.employee_leave_management_system.model.Employee;
import com.example.employee_leave_management_system.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/employees")
public class EmployeeController
{
    @Autowired
    EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<Employee> addingEmployees( @Valid @RequestBody Employee employee)
    {
        Employee newMap = employeeService.addEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(newMap);
    }

    @GetMapping()
    public List<Employee> getAllEmployees()
    {
        return employeeService.getAllEmployee();
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Map<String,String>> cancellationLeave(@PathVariable String employeeId)
    {
        Employee employee = employeeService.cancellationEmployee(employeeId);
        Map<String,String>  newMap = new HashMap<>();
        newMap.put("message","Employee Deleted Successfully");
        return  ResponseEntity.status(HttpStatus.OK).body(newMap);
    }

//    @DeleteMapping("/{employeeName}")
//    public ResponseEntity<String> cancellationLeave(@PathVariable String employeeName, @RequestParam LeaveStatus leaveStatus)
//    {
//        String newMap =employeeService.cancellationLeave(employeeName,leaveStatus);
//        return ResponseEntity.status(HttpStatus.OK).body(newMap);
//    }
}
