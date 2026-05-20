package com.example.employee_leave_management_system.model;

import com.example.employee_leave_management_system.enums.LeaveStatus;
import com.example.employee_leave_management_system.enums.LeaveType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Document(collection = "Leaves")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Leave
{
    private int totalLeaves;
    private String employeeName;
    private String employeeId;
    private String applyingToManager;
    private LeaveStatus leaveStatus;
    private LeaveType leaveType;
    private long numberOfLeaves;
    private long remainingLeaves;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

}
