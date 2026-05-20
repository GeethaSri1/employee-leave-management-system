package com.example.employee_leave_management_system.repository;

import com.example.employee_leave_management_system.enums.LeaveStatus;
import com.example.employee_leave_management_system.model.Employee;
import com.example.employee_leave_management_system.model.Leave;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveRepository extends MongoRepository<Leave , String>
{
    @Query("{'employeeName':?0}")
    Leave  findByEmployeeName(String employeeName);

    @Query("{'employeeId':?0}")
    List<Leave> findByEmployeeId(String employeeId);

    @Query("{'teamName':?0}")
    List<Leave> findByTeam(String teamName);

//    @Query("{'employeeName':?0,'leaveStatus':?1}")
//    String cancellationLeave(String employeeName, LeaveStatus leaveStatus);
}
