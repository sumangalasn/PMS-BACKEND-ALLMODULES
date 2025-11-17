import React from 'react';
import { Routes, Route, Navigate } from 'react-router-dom';
import Login from '../components/Login';
import Signup from '../components/Signup';
import ProtectedRoute from '../components/ProtectedRoute';
import AdminIndex from '../pages/admin/index';
import EmployeeIndex from '../pages/employee/index';
import ClientIndex from '../pages/client/index';
import NotFound from '../pages/NotFound';
import AdminInvoices from "../pages/admin/invoices/AdminInvoices";


export default function AppRoutes(){
  return (
    <Routes>
      <Route path="/" element={<Navigate to="/login" replace />} />
      <Route path="/login" element={<Login />} />
      <Route path="/signup" element={<Signup />} />

      <Route element={<ProtectedRoute/>}>
        <Route path="/admin/*" element={<AdminIndex/>} />
        <Route path="/employee/*" element={<EmployeeIndex/>} />
        <Route path="/client/*" element={<ClientIndex/>} />
        <Route path="/admin/invoices" element={<AdminInvoices />} />

      </Route>

      <Route path="*" element={<NotFound/>} />
    </Routes>
  );
}
