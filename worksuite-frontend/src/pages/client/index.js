import React from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import Navbar from '../../components/Navbar';
import Sidebar from '../../components/Sidebar';
import ClientDashboard from './dashboard/ClientDashboard';
import ClientProjects from './projects/ClientProjects';
import ClientInvoices from './invoices/ClientInvoices';

export default function ClientIndex(){
  const role = 'client';
  return (
    <div>
      <Navbar />
      <div style={{display:'flex'}}>
        <Sidebar role={role} />
        <main style={{flex:1, padding:20}}>
          <Routes>
            <Route path="/" element={<ClientDashboard />} />
            <Route path="projects" element={<ClientProjects />} />
            <Route path="invoices" element={<ClientInvoices />} />
            <Route path="*" element={<Navigate to="/client" replace />} />
          </Routes>
        </main>
      </div>
    </div>
  );
}
