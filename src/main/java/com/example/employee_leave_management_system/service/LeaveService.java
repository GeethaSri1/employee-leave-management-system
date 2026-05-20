package com.example.employee_leave_management_system.service;

import com.example.employee_leave_management_system.enums.LeaveStatus;
import com.example.employee_leave_management_system.exceptions.InvalidLeaveRequest;
import com.example.employee_leave_management_system.exceptions.LeaveNotFoundException;
import com.example.employee_leave_management_system.model.Employee;
import com.example.employee_leave_management_system.model.Leave;
import com.example.employee_leave_management_system.model.LeaveHistory;
import com.example.employee_leave_management_system.repository.EmployeeRepository;
import com.example.employee_leave_management_system.repository.LeaveHistoryRepository;
import com.example.employee_leave_management_system.repository.LeaveRepository;
import com.mongodb.client.result.UpdateResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class LeaveService {
    @Autowired
    LeaveRepository leaveRepository;
    @Autowired
    MongoTemplate mongoTemplate;
    @Autowired
    EmployeeService employeeService;
    @Autowired
    EmployeeRepository employeeRepository;
    @Autowired
    LeaveHistoryRepository leaveHistoryRepository;

    //applying leave
    public Leave applyingLeave(Leave leave) {
        Employee employee = employeeRepository.findByEmployeeName(leave.getEmployeeName());
        Employee manager = employeeRepository.findByEmployeeName(leave.getApplyingToManager());
        Duration duration = Duration.between(leave.getStartDate(), leave.getEndDate());
        long Days = duration.toDays();
        leave.setNumberOfLeaves(Days);
        if(noSelfOverLapping(leave.getEmployeeId(),leave.getStartDate(),leave.getEndDate()))
        {
            throw  new InvalidLeaveRequest("Already leave exists b/w these dates ");
        }
        if (manager.getEmployeeRole().equals("MANAGER") && employee.getTeamName().equals(manager.getTeamName())) {
            if (Days > 0)
            {
                if (employee.isActive() && manager.isActive())
                {
                    leaveRepository.save(leave);
                } else
                {
                    throw new LeaveNotFoundException("No leaves found");
                }
            }
            else
            {
                throw new InvalidLeaveRequest("Days must be greater than Zero");
            }
        }
        leaveHistoryRepository.save(new LeaveHistory(leave.getEmployeeName(), leave.getEmployeeId(),leave.getLeaveStatus(),leave.getLeaveType(), LocalDateTime.now()));
        return leave;
    }

    //get All Leave
    public List<Leave> getAllLeaves() {
        return leaveRepository.findAll();
    }

    //update leaves approved

    public String updatingLeave(String employeeName, String managerName, LeaveStatus leaveStatus) {
        Employee employee = employeeRepository.findByEmployeeName(employeeName);
        Employee manager = employeeRepository.findByEmployeeName(managerName);
        Leave leave = leaveRepository.findByEmployeeName(employeeName);
        if (employee == null || manager == null) {
            throw new RuntimeException("Employee or Manager not found");
        }
        if (leave.getLeaveStatus().equals(leaveStatus.APPLIED) && employee.getTeamName().equals(manager.getTeamName())) {
            if(teamOverLap(employee.getTeamName(),leave.getStartDate(),leave.getEndDate())>=2)
            {
                throw new InvalidLeaveRequest("No two members from same team take leave");
            }
            if (employee.isActive())
            {
                Query query = new Query();
                query.addCriteria(Criteria.where("employeeName").is(employeeName));
                Update update = new Update();
                update.set("leaveStatus", LeaveStatus.APPROVED);
                UpdateResult result = mongoTemplate.updateFirst(query, update, Leave.class);
                leave.setRemainingLeaves(employee.getTotalLeaves() - leave.getNumberOfLeaves());
                return "Leave Approved  successfully by manager :   " + managerName;
            } else {
                return "Leave rejected by manager : " + managerName;
            }
        }
        leaveHistoryRepository.save(new LeaveHistory(leave.getEmployeeName(),leave.getEmployeeId(),leave.getLeaveStatus(),leave.getLeaveType(),LocalDateTime.now()));
        return employeeName;
    }

    //noSelfOverLapping
    public boolean noSelfOverLapping(String employeeId, LocalDateTime startDate, LocalDateTime endDate)
    {
        List<Leave> leaveapply = leaveRepository.findByEmployeeId(employeeId);
        for(Leave leave1:leaveapply) {
            if(leave1.getLeaveStatus()!=LeaveStatus.REJECTED && leave1.getLeaveStatus()!=LeaveStatus.CANCELLED)
            {
                if (!startDate.isAfter(leave1.getEndDate()) && !endDate.isBefore(leave1.getStartDate())) {
                    return true;
                }
            }
        }
        return false;
    }

    //teamOverLap
    public int teamOverLap(String teamName,LocalDateTime startDate,LocalDateTime endTime)
    {
        List<Leave> leaveApply = new ArrayList<>();
        List<Leave> leave = leaveRepository.findByTeam(teamName);
        for(Leave leave1: leave)
        {
            if(leave1.getLeaveStatus()!=LeaveStatus.REJECTED && leave1.getLeaveStatus()!=LeaveStatus.CANCELLED)
            {
                if(!startDate.isAfter(leave1.getEndDate()) && !endTime.isBefore(leave1.getStartDate()))
                {
                     leaveApply.add(leave1);
                }
            }
        }
        return leaveApply.size();

    }
}
