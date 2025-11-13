package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.AttendanceRequest;
import com.example.dashboard.admin.dto.response.AttendanceResponse;
import com.example.dashboard.admin.entity.Attendance;
import com.example.dashboard.admin.repository.AttendanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceResponse markAttendance(AttendanceRequest request) {
        Attendance attendance = Attendance.builder()
                .employeeId(request.getEmployeeId())
                .date(request.getDate())
                .status(Attendance.AttendanceStatus.valueOf(request.getStatus()))
                .clockIn(request.getClockIn())
                .clockOut(request.getClockOut())
                .workingFrom(request.getWorkingFrom())
                .clockInIp(request.getClockInIp())
                .clockOutIp(request.getClockOutIp())
                .build();
        attendanceRepository.save(attendance);
        return mapToResponse(attendance);
    }

    public List<AttendanceResponse> getAttendanceByEmployeeAndDateRange(Long employeeId, LocalDate start, LocalDate end) {
        return attendanceRepository.findByEmployeeIdAndDateBetween(employeeId, start, end)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public Map<String, Long> getAttendanceSummary(Long employeeId, LocalDate start, LocalDate end) {
        List<Attendance> records = attendanceRepository.findByEmployeeIdAndDateBetween(employeeId, start, end);

        long totalDays = records.size();
        long present = records.stream().filter(a -> a.getStatus() == Attendance.AttendanceStatus.PRESENT).count();
        long absent = records.stream().filter(a -> a.getStatus() == Attendance.AttendanceStatus.ABSENT).count();
        long late = records.stream().filter(a -> a.getStatus() == Attendance.AttendanceStatus.LATE).count();
        long halfDay = records.stream().filter(a -> a.getStatus() == Attendance.AttendanceStatus.HALF_DAY).count();

        Map<String, Long> summary = new LinkedHashMap<>();
        summary.put("totalWorkingDays", totalDays);
        summary.put("daysPresent", present);
        summary.put("daysAbsent", absent);
        summary.put("daysLate", late);
        summary.put("halfDays", halfDay);

        return summary;
    }

    private AttendanceResponse mapToResponse(Attendance attendance) {
        return AttendanceResponse.builder()
                .id(attendance.getId())
                .employeeId(attendance.getEmployeeId())
                .date(attendance.getDate())
                .status(attendance.getStatus().name())
                .clockIn(attendance.getClockIn())
                .clockOut(attendance.getClockOut())
                .workingFrom(attendance.getWorkingFrom())
                .build();
    }
}
