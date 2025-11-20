import React from "react";
import { Routes, Route, Navigate } from "react-router-dom";

// AUTH
import Login from "../components/Login";
import Signup from "../components/Signup";
import ProtectedRoute from "../components/ProtectedRoute";

// LAYOUTS
import AdminIndex from "../pages/admin/index";
import EmployeeIndex from "../pages/employee/index";
import ClientIndex from "../pages/client/index";

// ADMIN PAGES
import AdminDashboard from "../pages/admin/dashboard/AdminDashboard";
import AdminClients from "../pages/admin/clients/AdminClients";
import AdminEmployees from "../pages/admin/employees/AdminEmployees";
import AdminProjects from "../pages/admin/projects/AdminProjects";
import AdminTasks from "../pages/admin/tasks/AdminTasks";

// CALENDAR
import AdminTaskCalendar from "../pages/admin/tasks/AdminTaskCalendar";

// Finance / Docs
import AdminInvoices from "../pages/admin/invoices/AdminInvoices";
import AdminEstimates from "../pages/admin/estimates/AdminEstimates";
import AdminPayments from "../pages/admin/payments/AdminPayments";
import AdminExpenses from "../pages/admin/expenses/AdminExpenses";
import AdminNotices from "../pages/admin/notices/AdminNotices";

// ⭐ EVENTS
import AdminEvents from "../pages/admin/events/AdminEvents";


// Attendance
import AdminAttendance from "../pages/admin/attendance/AdminAttendance";
import AdminMarkAttendance from "../pages/admin/attendance/AdminMarkAttendance";
import AdminClockIn from "../pages/admin/attendance/AdminClockIn";
import AdminClockOut from "../pages/admin/attendance/AdminClockOut";
import AdminAttendanceSettings from "../pages/admin/attendance/AdminAttendanceSettings";

// ⭐ TIME LOGS
import AdminTimeLogs from "../pages/admin/timeLogs/AdminTimeLogs";

// Other Admin pages
import AdminTickets from "../pages/admin/tickets/AdminTickets";
import AdminEmailSettings from "../pages/admin/email/AdminEmailSettings";
import AdminCurrencies from "../pages/admin/currencies/AdminCurrencies";
import AdminThemeSettings from "../pages/admin/theme/AdminThemeSettings";
import AdminFinanceReport from "../pages/admin/finance/AdminFinanceReport";
import AdminIncomeExpenseReport from "../pages/admin/reports/IncomeExpenseReport";
import AdminRolePermissions from "../pages/admin/roles/AdminRolePermissions";

// EMPLOYEE PAGES
import EmployeeDashboard from "../pages/employee/dashboard/EmpDashboard";
import EmployeeProjects from "../pages/employee/projects/EmpProjects";
import EmployeeTasks from "../pages/employee/tasks/EmpTasks";
import EmployeeAttendance from "../pages/employee/attendance/EmpAttendance";
import EmployeeTickets from "../pages/employee/tickets/EmpTickets";
import EmployeeMessages from "../pages/employee/messages/EmpMessages";
import EmployeeStickyNotes from "../pages/employee/stickynotes/EmpStickyNotes";
import EmployeeNotices from "../pages/employee/notices/EmpNotices";

// CLIENT PAGES
import ClientDashboard from "../pages/client/dashboard/ClientDashboard";
import ClientProjects from "../pages/client/projects/ClientProjects";
import ClientInvoices from "../pages/client/invoices/ClientInvoices";
import ClientTickets from "../pages/client/tickets/ClientTickets";
import ClientEstimates from "../pages/client/estimates/ClientEstimates";
import ClientIssues from "../pages/client/issues/ClientIssues";
import ClientStickyNotes from "../pages/client/stickynotes/ClientStickyNotes";

// OTHER
import NotFound from "../pages/NotFound";

export default function AppRoutes() {
  return (
    <Routes>

      {/* PUBLIC */}
      <Route path="/" element={<Navigate to="/login" replace />} />
      <Route path="/login" element={<Login />} />
      <Route path="/signup" element={<Signup />} />

      {/* PROTECTED ROUTES */}
      <Route element={<ProtectedRoute />}>

        {/* ------------ ADMIN ------------- */}
        <Route path="/admin" element={<AdminIndex />}>

          <Route path="dashboard" element={<AdminDashboard />} />
          <Route path="clients" element={<AdminClients />} />
          <Route path="employees" element={<AdminEmployees />} />
          <Route path="projects" element={<AdminProjects />} />
          <Route path="tasks" element={<AdminTasks />} />
          <Route path="task-calendar" element={<AdminTaskCalendar />} />

          {/* Financial */}
          <Route path="invoices" element={<AdminInvoices />} />
          <Route path="estimates" element={<AdminEstimates />} />
          <Route path="payments" element={<AdminPayments />} />
          <Route path="expenses" element={<AdminExpenses />} />

          {/* ⭐ EVENTS */}
          <Route path="events" element={<AdminEvents />} />

          {/* Notices */}
          <Route path="notices" element={<AdminNotices />} />

          {/* Attendance */}
          <Route path="attendance" element={<AdminAttendance />} />
          <Route path="attendance/mark" element={<AdminMarkAttendance />} />
          <Route path="attendance/clock-in" element={<AdminClockIn />} />
          <Route path="attendance/clock-out" element={<AdminClockOut />} />
          <Route path="attendance-settings" element={<AdminAttendanceSettings />} />

          {/* ⭐ TIME LOGS */}
         <Route path="timelogs" element={<AdminTimeLogs />} />

          {/* Tools */}
          <Route path="tickets" element={<AdminTickets />} />
          <Route path="email-settings" element={<AdminEmailSettings />} />
          <Route path="currencies" element={<AdminCurrencies />} />
          <Route path="theme-settings" element={<AdminThemeSettings />} />

          {/* Reports */}
          <Route path="finance" element={<AdminFinanceReport />} />
          <Route path="income-expense-report" element={<AdminIncomeExpenseReport />} />

          {/* Roles */}
          <Route path="role-permissions" element={<AdminRolePermissions />} />

        </Route>

        {/* ------------ EMPLOYEE ------------ */}
        <Route path="/employee" element={<EmployeeIndex />}>
          <Route path="dashboard" element={<EmployeeDashboard />} />
          <Route path="projects" element={<EmployeeProjects />} />
          <Route path="tasks" element={<EmployeeTasks />} />
          <Route path="attendance" element={<EmployeeAttendance />} />
          <Route path="tickets" element={<EmployeeTickets />} />
          <Route path="messages" element={<EmployeeMessages />} />
          <Route path="stickynotes" element={<EmployeeStickyNotes />} />
          <Route path="notices" element={<EmployeeNotices />} />
        </Route>

        {/* ------------ CLIENT ------------ */}
        <Route path="/client" element={<ClientIndex />}>
          <Route path="dashboard" element={<ClientDashboard />} />
          <Route path="projects" element={<ClientProjects />} />
          <Route path="invoices" element={<ClientInvoices />} />
          <Route path="tickets" element={<ClientTickets />} />
          <Route path="estimates" element={<ClientEstimates />} />
          <Route path="issues" element={<ClientIssues />} />
          <Route path="stickynotes" element={<ClientStickyNotes />} />
        </Route>

      </Route>

      {/* 404 */}
      <Route path="*" element={<NotFound />} />

    </Routes>
  );
}
