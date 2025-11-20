import React, { useEffect, useState } from "react";
import axios from "axios";  // ✅ FIXED
import employeeService from "../../../services/employeeService"; // ✅ FIXED PATH

export default function EmployeeDashboard() {
  const [stats, setStats] = useState({
    totalProjects: 0,
    totalHours: 0,
    pendingTasks: 0,
    completedTasks: 0,
  });

  useEffect(() => {
    loadDashboard();
  }, []);

  const loadDashboard = async () => {
    try {
      const res = await axios.get("/api/employee/dashboard");
      setStats(res.data);
    } catch (err) {
      console.error("Failed to load dashboard");
    }
  };

  return (
    <div style={{ padding: "20px" }}>
      <h2>Employee Dashboard</h2>

      <div style={{ display: "flex", gap: "20px", marginTop: "20px" }}>
        <Box title="Total Projects" value={stats.totalProjects} />
        <Box title="Total Hours Logged" value={stats.totalHours} />
        <Box title="Total Pending Tasks" value={stats.pendingTasks} />
        <Box title="Total Completed Tasks" value={stats.completedTasks} />
      </div>
    </div>
  );
}

function Box({ title, value }) {
  return (
    <div
      style={{
        width: "200px",
        padding: "20px",
        background: "#fff",
        borderRadius: "10px",
        boxShadow: "0 2px 5px rgba(0,0,0,0.1)",
        textAlign: "center",
      }}
    >
      <h4>{title}</h4>
      <h2>{value}</h2>
    </div>
  );
}
