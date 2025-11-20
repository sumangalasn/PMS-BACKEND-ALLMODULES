import React from 'react';
import { Routes, Route, Navigate, Outlet } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import Sidebar from '../../components/Sidebar';

// Admin Pages
import AdminDashboard from './dashboard/AdminDashboard';
import AdminClients from './clients/AdminClients';
import AdminEmployees from './employees/AdminEmployees';
import AdminProjects from './projects/AdminProjects';
import AdminTasks from './tasks/AdminTasks';
import AdminInvoices from './invoices/AdminInvoices';
import AdminReports from './reports/AdminFinanceReport';
import AdminSettings from './settings/AdminAccountSettings';

// Task Calendar
import AdminTaskCalendar from './task-calendar/AdminTaskCalendar';

// Attendance
import AdminAttendance from './attendance/AdminAttendance';

// Estimates
import AdminEstimates from './estimates/AdminEstimates';

// Payments
import AdminPayments from './payments/AdminPayments';

// Expenses
import AdminExpenses from './expenses/AdminExpenses';

// Events
import AdminEvents from './events/AdminEvents';

// Tickets
import AdminTickets from './tickets/AdminTickets';

// Notices  ✅
import AdminNotices from './notices/AdminNotices';

// Time Logs
import AdminTimeLogs from './timelogs/AdminTimeLogs';

export default function AdminIndex() {
  const role = 'admin';

  return (
    <div>
      <Navbar />

      <div style={{ display: 'flex' }}>
        <Sidebar role={role} />

        <main style={{ flex: 1, padding: 20 }}>
          <Outlet />

          <Routes>
            <Route path="/" element={<AdminDashboard />} />

            {/* Clients */}
            <Route path="clients" element={<AdminClients />} />

            {/* Notices  ✅ NEW ROUTE */}
            <Route path="notices" element={<AdminNotices />} />

            {/* Employees */}
            <Route path="employees" element={<AdminEmployees />} />

            {/* Projects */}
            <Route path="projects" element={<AdminProjects />} />

            {/* Tasks */}
            <Route path="tasks" element={<AdminTasks />} />

            {/* Tickets */}
            <Route path="tickets" element={<AdminTickets />} />

            {/* Other Modules */}
            <Route path="invoices" element={<AdminInvoices />} />
            <Route path="estimates" element={<AdminEstimates />} />
            <Route path="payments" element={<AdminPayments />} />
            <Route path="expenses" element={<AdminExpenses />} />
            <Route path="events" element={<AdminEvents />} />
            <Route path="timelogs" element={<AdminTimeLogs />} />
            <Route path="task-calendar" element={<AdminTaskCalendar />} />
            <Route path="attendance" element={<AdminAttendance />} />
            <Route path="reports" element={<AdminReports />} />
            <Route path="settings" element={<AdminSettings />} />

            <Route path="*" element={<Navigate to="/admin" replace />} />
          </Routes>
        </main>
      </div>
    </div>
  );
}
