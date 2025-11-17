import React from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import Sidebar from '../../components/Sidebar';
import EmployeeDashboard from './dashboard/EmployeeDashboard';
import EmployeeProjects from './projects/EmployeeProjects';
import EmployeeTasks from './tasks/EmployeeTasks';

export default function EmployeeIndex(){
  const role = 'employee';
  return (
    <div>
      <Navbar />
      <div style={{display:'flex'}}>
        <Sidebar role={role} />
        <main style={{flex:1, padding:20}}>
          <Routes>
            <Route path="/" element={<EmployeeDashboard />} />
            <Route path="projects" element={<EmployeeProjects />} />
            <Route path="tasks" element={<EmployeeTasks />} />
            <Route path="*" element={<Navigate to="/employee" replace />} />
          </Routes>
        </main>
      </div>
    </div>
  );
}
