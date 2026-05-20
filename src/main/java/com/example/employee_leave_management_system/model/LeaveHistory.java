package com.example.employee_leave_management_system.model;

import com.example.employee_leave_management_system.enums.LeaveStatus;
import com.example.employee_leave_management_system.enums.LeaveType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "LeaveHistory")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LeaveHistory
{
    @Id
    private String id;
    private String employeeName;
    private String employeeId;
    private LeaveStatus leaveStatus;
    private LeaveType leaveType;
    private LocalDateTime appliedOn;

    public LeaveHistory(String employeeName, String employeeId, LeaveStatus leaveStatus, LeaveType leaveType, LocalDateTime appliedOn) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.leaveStatus = leaveStatus;
        this.leaveType = leaveType;
        this.appliedOn = appliedOn;
    }
}