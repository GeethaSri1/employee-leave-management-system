package com.example.employee_leave_management_system.controller;

import com.example.employee_leave_management_system.enums.LeaveStatus;
import com.example.employee_leave_management_system.model.Leave;
import com.example.employee_leave_management_system.service.LeaveService;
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
@RequestMapping("/leaves")
public class LeaveController
{
    @Autowired
    LeaveService leaveService;

    //applying leave
    @PostMapping
    public ResponseEntity<Leave> applyingLeave(@Valid @RequestBody Leave leave)
    {
       Leave newMap= leaveService.applyingLeave(leave);
       return ResponseEntity.status(HttpStatus.CREATED).body(newMap);
    }

    //get all leaves
    @GetMapping()
    public List<Leave> getAllLeaves()
    {
        return leaveService.getAllLeaves();
    }

    //updating leaves
    @PutMapping("/updatedleaves/{employeeName}/{managerName}")
    public ResponseEntity<Map<String, String>> updatedleaves(@Valid @PathVariable String employeeName,@PathVariable String managerName,@RequestParam LeaveStatus leaveStatus)
    {
        String message = leaveService.updatingLeave(employeeName,managerName,leaveStatus);

        Map<String,String> newMap= new HashMap<>();
        newMap.put("message",message);
        return ResponseEntity.status(HttpStatus.OK).body(newMap);
    }

}
