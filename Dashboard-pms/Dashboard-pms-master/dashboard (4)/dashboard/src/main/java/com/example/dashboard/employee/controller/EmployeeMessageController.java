package com.example.dashboard.employee.controller;

import com.example.dashboard.employee.dto.request.EmployeeMessageRequest;
import com.example.dashboard.employee.dto.response.EmployeeMessageResponse;
import com.example.dashboard.employee.entity.EmployeeMessageStatus;
import com.example.dashboard.employee.service.EmployeeMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee/messages")
@RequiredArgsConstructor
public class EmployeeMessageController {

    private final EmployeeMessageService service;

    // ✅ Send message
    @PostMapping
    public EmployeeMessageResponse sendMessage(@RequestBody EmployeeMessageRequest request) {
        return service.sendMessage(request);
    }

    // ✅ Get chat between two employees
    @GetMapping("/chat")
    public List<EmployeeMessageResponse> getChat(@RequestParam Long senderId, @RequestParam Long receiverId) {
        return service.getChat(senderId, receiverId);
    }

    // ✅ Get all messages for a user
    @GetMapping("/user/{userId}")
    public List<EmployeeMessageResponse> getMessagesForUser(@PathVariable Long userId) {
        return service.getAllMessagesForUser(userId);
    }

    // ✅ Update message status
    @PutMapping("/{id}/status")
    public EmployeeMessageResponse updateMessageStatus(@PathVariable Long id,
                                                       @RequestParam EmployeeMessageStatus status) {
        return service.updateMessageStatus(id, status);
    }
}
