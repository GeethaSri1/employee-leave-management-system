package com.example.employee_leave_management_system.exceptions;

public class InvalidLeaveRequest extends RuntimeException
{
    public InvalidLeaveRequest(String message) {
        super(message);
    }
}
