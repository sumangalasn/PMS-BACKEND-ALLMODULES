package com.example.dashboard.employee.controller;

import com.example.dashboard.employee.dto.request.EmployeeNoticeRequest;
import com.example.dashboard.employee.dto.response.EmployeeNoticeResponse;
import com.example.dashboard.employee.service.EmployeeNoticeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee/notices")
@RequiredArgsConstructor
public class EmployeeNoticeController {

    private final EmployeeNoticeService service;

    @PostMapping
    public EmployeeNoticeResponse createNotice(@RequestBody EmployeeNoticeRequest request) {
        return service.createNotice(request);
    }

    @GetMapping
    public List<EmployeeNoticeResponse> getAllNotices() {
        return service.getAllNotices();
    }

    @GetMapping("/{id}")
    public EmployeeNoticeResponse getNoticeById(@PathVariable Long id) {
        return service.getNoticeById(id);
    }

    @GetMapping("/active")
    public List<EmployeeNoticeResponse> getActiveNotices() {
        return service.getActiveNotices();
    }

    @PutMapping("/{id}")
    public EmployeeNoticeResponse updateNotice(@PathVariable Long id,
                                               @RequestBody EmployeeNoticeRequest request) {
        return service.updateNotice(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteNotice(@PathVariable Long id) {
        service.deleteNotice(id);
        return "Notice deleted successfully!";
    }
}
