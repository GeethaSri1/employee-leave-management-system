package com.example.employee_leave_management_system.service;

import com.example.employee_leave_management_system.enums.LeaveStatus;
import com.example.employee_leave_management_system.model.Employee;
import com.example.employee_leave_management_system.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class EmployeeService
{
    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    MongoTemplate mongoTemplate;

    //adding an employee
    public Employee addEmployee(Employee employee)
    {
        if(employee.getEmployeeName()==null || employee.getEmployeeName().isBlank())
        {
            throw new RuntimeException("EmployeeName not null and Blank");
        }
       Employee existingEmployee = employeeRepository.findByEmployeeId(employee.getEmployeeId()) ;
        if(existingEmployee!= null)
        {
            throw  new RuntimeException("Employee Exists Already with this id ");
        }
        employeeRepository.save(employee);
        return employee;
    }

    public List<Employee> getAllEmployee()
    {
        return  employeeRepository.findAll();
    }


    //restore leaves
    public void restoreLeave(String employeeName ,int totalLeaves)
    {
        Employee employee = employeeRepository.findByEmployeeName(employeeName);
    }

    //reduce leaves
    public void reduceLeave(String employeeName,int totalLeaves)
    {
        Employee employee = employeeRepository.findByEmployeeName(employeeName);
    }

    public Employee cancellationEmployee(String employeeId )
    {
        Employee employee = employeeRepository.cancellationEmployee(employeeId);
        if(employeeId.equals(employeeId))
        {
            employee.setDeleted(true);
            return employeeRepository.save(employee);
        }
        throw new RuntimeException("Employee not found with applied");
    }

}
