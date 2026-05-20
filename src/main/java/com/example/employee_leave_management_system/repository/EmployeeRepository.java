package com.example.employee_leave_management_system.repository;

import com.example.employee_leave_management_system.enums.LeaveStatus;
import com.example.employee_leave_management_system.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String>
{
    @Query("{'employeeName':?0}")
    Employee findByEmployeeName(String employeeName);

    @Query("{'employeeId':?0}")
    Employee findByEmployeeId(String employeeId);

    @Query("{'teamName':?0}")
    Employee findByTeam(String teamName);

    @Query("{'employeeId':?0}")
    Employee cancellationEmployee(String employeeId);

//    @Query("{'employeeName':?0,'leaveStatus':?1}")
//    Employee cancellationLeave(String employeeName, LeaveStatus leaveStatus);


}