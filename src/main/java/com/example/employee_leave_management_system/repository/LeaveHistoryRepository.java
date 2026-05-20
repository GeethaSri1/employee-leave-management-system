package com.example.employee_leave_management_system.repository;

import com.example.employee_leave_management_system.model.Leave;
import com.example.employee_leave_management_system.model.LeaveHistory;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaveHistoryRepository  extends MongoRepository<LeaveHistory,String>
{

}
