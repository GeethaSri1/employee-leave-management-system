package com.example.employee_leave_management_system.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handler(Exception ex) {
        Map<String, Object> newMap = new HashMap<>();
        newMap.put("message", "this is a global Exception");
        newMap.put("error", ex.getMessage());
        newMap.put("type", ex.getClass().getSimpleName());
        newMap.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        newMap.put("timeStamp", LocalDate.now());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(newMap);
    }

    @ExceptionHandler(InvalidLeaveRequest.class)
    public ResponseEntity<Map<String, Object>> handler(InvalidLeaveRequest ex) {
        Map<String, Object> map = new HashMap<>();
        map.put("message", "this is a InvalidLeaveRequest Exception");
        map.put("error", ex.getMessage());
        map.put("type", ex.getClass().getSimpleName());
        map.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        map.put("timeStamp", LocalDate.now());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(map);
    }

    @ExceptionHandler(LeaveNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handler(LeaveNotFoundException ex) {
        Map<String, Object> map = new HashMap<>();
        map.put("message", "this is a LeaveNotFoundException");
        map.put("error", ex.getMessage());
        map.put("type", ex.getClass().getSimpleName());
        map.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        map.put("timeStamp", LocalDate.now());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(map);
    }
}
