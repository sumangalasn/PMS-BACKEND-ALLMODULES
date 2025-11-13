package com.example.dashboard.employee.repository;

import com.example.dashboard.employee.entity.EmployeeMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeMessageRepository extends JpaRepository<EmployeeMessage, Long> {
    List<EmployeeMessage> findBySenderIdAndReceiverId(Long senderId, Long receiverId);
    List<EmployeeMessage> findByReceiverIdAndSenderId(Long receiverId, Long senderId);
}
