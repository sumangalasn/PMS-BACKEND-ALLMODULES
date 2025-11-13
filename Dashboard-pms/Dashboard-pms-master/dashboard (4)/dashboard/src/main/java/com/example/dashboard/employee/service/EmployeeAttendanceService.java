package com.example.dashboard.employee.service;

import com.example.dashboard.employee.dto.request.EmployeeAttendanceRequest;
import com.example.dashboard.employee.dto.response.EmployeeAttendanceResponse;
import com.example.dashboard.employee.entity.EmployeeAttendance;
import com.example.dashboard.employee.repository.EmployeeAttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeAttendanceService {

    private final EmployeeAttendanceRepository repository;
    public EmployeeAttendanceResponse markAttendance(EmployeeAttendanceRequest request) {
        EmployeeAttendance attendance = EmployeeAttendance.builder()
                .employeeId(request.getEmployeeId())
                .date(request.getDate())
                .status(request.getStatus())
                .clockInTime(request.getClockInTime())
                .clockOutTime(request.getClockOutTime())
                .workingFrom(request.getWorkingFrom())
                .clockInIp(request.getClockInIp())
                .clockOutIp(request.getClockOutIp())
                .build();

        EmployeeAttendance saved = repository.save(attendance);
        return toResponse(saved);
    }
    public EmployeeAttendanceResponse getAttendanceById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("Attendance not found with ID: " + id));
    }
    public List<EmployeeAttendanceResponse> getAttendanceByEmployee(Long employeeId) {
        return repository.findByEmployeeId(employeeId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    public List<EmployeeAttendanceResponse> getAttendanceBetweenDates(Long employeeId, LocalDate start, LocalDate end) {
        return repository.findByEmployeeIdAndDateBetween(employeeId, start, end)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    public void deleteAttendance(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("No attendance record found for ID: " + id);
        }
        repository.deleteById(id);
    }
    private EmployeeAttendanceResponse toResponse(EmployeeAttendance entity) {
        return EmployeeAttendanceResponse.builder()
                .id(entity.getId())
                .employeeId(entity.getEmployeeId())
                .date(entity.getDate())
                .status(entity.getStatus())
                .clockInTime(entity.getClockInTime())
                .clockOutTime(entity.getClockOutTime())
                .workingFrom(entity.getWorkingFrom())
                .clockInIp(entity.getClockInIp())
                .clockOutIp(entity.getClockOutIp())
                .build();
    }
}
