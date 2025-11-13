package com.example.dashboard.admin.repository;

import com.example.dashboard.admin.entity.AdminDashboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminDashboardRepository extends JpaRepository<AdminDashboard, Long> {

    @Query("SELECT a.todayAttendancePercentage FROM AdminDashboard a ORDER BY a.lastUpdatedAt DESC LIMIT 1")
    Double getTodayAttendancePercentage();

    @Query("SELECT SUM(a.totalClients) FROM AdminDashboard a")
    Long countClients();

    @Query("SELECT SUM(a.totalEmployees) FROM AdminDashboard a")
    Long countEmployees();

    @Query("SELECT SUM(a.totalProjects) FROM AdminDashboard a")
    Long countProjects();

    @Query("SELECT SUM(a.totalPaidInvoices) FROM AdminDashboard a")
    Long countPaidInvoices();

    @Query("SELECT SUM(a.totalHoursLogged) FROM AdminDashboard a")
    Long sumHoursLogged();

    @Query("SELECT SUM(a.totalPendingTasks) FROM AdminDashboard a")
    Long countPendingTasks();

    @Query("SELECT SUM(a.totalCompletedTasks) FROM AdminDashboard a")
    Long countCompletedTasks();

    @Query("SELECT SUM(a.resolvedTickets) FROM AdminDashboard a")
    Long countResolvedTickets();

    @Query("SELECT SUM(a.unresolvedTickets) FROM AdminDashboard a")
    Long countUnresolvedTickets();

    @Query("SELECT SUM(a.recentEarnings) FROM AdminDashboard a")
    Double sumRecentEarnings();
}
