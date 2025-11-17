import React from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import Sidebar from '../../components/Sidebar';
import AdminDashboard from './dashboard/AdminDashboard';
import AdminClients from './clients/AdminClients';
import AdminEmployees from './employees/AdminEmployees';
import AdminProjects from './projects/AdminProjects';
import AdminTasks from './tasks/AdminTasks';
import AdminInvoices from './invoices/AdminInvoices';
import AdminReports from './reports/AdminFinanceReport';
import AdminSettings from './settings/AdminAccountSettings';

export default function AdminIndex(){
  const role = 'admin';
  return (
    <div>
      <Navbar />
      <div style={{display:'flex'}}>
        <Sidebar role={role} />
        <main style={{flex:1, padding:20}}>
          <Routes>
            <Route path="/" element={<AdminDashboard />} />
            <Route path="clients" element={<AdminClients />} />
            <Route path="employees" element={<AdminEmployees />} />
            <Route path="projects" element={<AdminProjects />} />
            <Route path="tasks" element={<AdminTasks />} />
            <Route path="invoices" element={<AdminInvoices />} />
            <Route path="reports" element={<AdminReports />} />
            <Route path="settings" element={<AdminSettings />} />
            <Route path="*" element={<Navigate to="/admin" replace />} />
          </Routes>
        </main>
      </div>
    </div>
  );
}
