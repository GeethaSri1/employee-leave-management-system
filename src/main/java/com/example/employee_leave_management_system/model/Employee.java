package com.example.employee_leave_management_system.model;

import com.example.employee_leave_management_system.enums.LeaveStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Employees")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Employee
{
    @Id
    private String id;
    @NotBlank(message = "EmployeeName is not Blank")
    @NotNull(message = "EmployeeName is not null")
    private String employeeName;
    private String employeeId;
    private long totalLeaves ;
    private String teamName;
    private String employeeRole;
    private boolean isActive=true;
    private boolean isDeleted=false;
}
