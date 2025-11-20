import React from "react";
import { Routes, Route, Navigate } from "react-router-dom";

// Your pages
import Login from "./components/Login";
import Signup from "./components/Signup";
import ProtectedRoute from "./components/ProtectedRoute";

// Dashboards
import AdminIndex from "./pages/admin/index";
import EmployeeIndex from "./pages/employee/index";
import ClientIndex from "./pages/client/index";

export default function App() {
  return (
    <Routes>
      {/* Default Route */}
      <Route path="/" element={<Navigate to="/login" replace />} />

      {/* Public Routes */}
      <Route path="/login" element={<Login />} />
      <Route path="/signup" element={<Signup />} />

      {/* Protected Routes (Require token) */}
      <Route element={<ProtectedRoute />}>
        <Route path="/admin/*" element={<AdminIndex />} />
        <Route path="/employee/*" element={<EmployeeIndex />} />
        <Route path="/client/*" element={<ClientIndex />} />
      </Route>

      {/* Fallback */}
      <Route path="*" element={<Navigate to="/login" replace />} />
    </Routes>
  );
}
