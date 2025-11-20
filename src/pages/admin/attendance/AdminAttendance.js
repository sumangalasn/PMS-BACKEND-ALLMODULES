// React Admin Attendance UI (With Full CSS Included — ONE FILE ONLY)

import React, { useEffect, useState } from "react";
import adminService from "../../../services/adminService";
import Swal from "sweetalert2";

export default function AdminAttendance() {
  const [employees, setEmployees] = useState([]);
  const [attendance, setAttendance] = useState([]);
  const [summary, setSummary] = useState({
    totalDays: 0,
    present: 0,
    late: 0,
    halfDay: 0,
    absent: 0,
  });

  const [filters, setFilters] = useState({
    start: "",
    end: "",
    employeeId: "",
  });

  useEffect(() => {
    injectStyles(); // Load CSS
    loadEmployees();

    const end = new Date();
    const start = new Date();
    start.setDate(end.getDate() - 7);

    setFilters({ start: iso(start), end: iso(end), employeeId: "" });
  }, []);

  useEffect(() => {
    if (filters.start && filters.end) loadAttendance();
  }, [filters]);

  const iso = (d) => d.toISOString().slice(0, 10);

  async function loadEmployees() {
    const res = await adminService.getEmployees();
    setEmployees(res.data || []);
  }

  async function loadAttendance() {
    const res = await adminService.getAttendance(filters);
    const data = res.data;

    setAttendance(data.records || []);
    setSummary(data.summary || {});
  }

  function handleChange(e) {
    setFilters({ ...filters, [e.target.name]: e.target.value });
  }

  return (
    <div className="attendance-container">
      <button className="mark-btn">Mark Attendance</button>

      {/* Filters */}
      <div className="filter-box">
        <div className="filter-row">
          <div>
            <label>Select Date Range</label>
            <input type="date" name="start" value={filters.start} onChange={handleChange} />
            <input type="date" name="end" value={filters.end} onChange={handleChange} />
          </div>

          <div>
            <label>Employee Name</label>
            <select name="employeeId" value={filters.employeeId} onChange={handleChange}>
              <option value="">All</option>
              {employees.map((emp) => (
                <option key={emp.id} value={emp.id}>
                  {emp.name}
                </option>
              ))}
            </select>
          </div>

          <button className="apply-btn">Apply</button>
        </div>
      </div>

      {/* Summary Cards */}
      <div className="summary-grid">
        <SummaryCard title="Total Working Days" value={summary.totalDays} color="#2F3640" />
        <SummaryCard title="Days Present" value={summary.present} color="#4CAF50" />
        <SummaryCard title="Days Late" value={summary.late} color="#E74C3C" />
        <SummaryCard title="Half Day" value={summary.halfDay} color="#F1C40F" />
        <SummaryCard title="Days Absent" value={summary.absent} color="#2980B9" />
      </div>

      {/* Attendance Table */}
      <div className="table-box">
        <table>
          <thead>
            <tr>
              <th>Date</th>
              <th>Status</th>
              <th>Clock In</th>
              <th>Clock Out</th>
              <th>Others</th>
            </tr>
          </thead>
          <tbody>
            {attendance.map((a) => (
              <tr key={a.id}>
                <td>{a.date}</td>
                <td>
                  <span className="status-present">{a.status}</span>
                </td>
                <td>{a.clockIn}</td>
                <td>{a.clockOut}</td>
                <td>
                  <div>Clock In IP: {a.clockInIp}</div>
                  <div>Clock Out IP: {a.clockOutIp}</div>
                  <div>Working From: {a.location}</div>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}

function SummaryCard({ title, value, color }) {
  return (
    <div className="summary-card" style={{ background: color }}>
      <div className="summary-title">{title}</div>
      <div className="summary-value">{value}</div>
    </div>
  );
}

/* =====================================================
   CSS INJECTOR — adds CSS automatically to document head
======================================================*/
function injectStyles() {
  if (document.getElementById("attendance-css")) return;

  const css = `
  .attendance-container {
    padding: 20px;
    background: #f5f6fa;
    min-height: 100vh;
    font-family: 'Inter', sans-serif;
  }

  .mark-btn {
    background: #e74c3c;
    color: white;
    padding: 10px 18px;
    border-radius: 6px;
    border: none;
    cursor: pointer;
    font-weight: 600;
    margin-bottom: 15px;
  }

  .mark-btn:hover {
    background: #d33828;
  }

  .apply-btn {
    background: #3498db;
    color: white;
    padding: 8px 16px;
    border-radius: 6px;
    border: none;
    cursor: pointer;
    height: 38px;
    margin-top: 20px;
  }

  .apply-btn:hover {
    background: #2380c2;
  }

  .filter-box {
    background: white;
    padding: 15px;
    border-radius: 8px;
    margin-bottom: 20px;
    box-shadow: 0 2px 6px rgba(0,0,0,0.08);
  }

  .filter-row {
    display: flex;
    align-items: center;
    justify-content: space-between;
  }

  .filter-row input,
  .filter-row select {
    padding: 8px;
    border: 1px solid #ddd;
    border-radius: 6px;
    margin-right: 10px;
  }

  .summary-grid {
    display: grid;
    grid-template-columns: repeat(5, 1fr);
    gap: 12px;
    margin-bottom: 20px;
  }

  .summary-card {
    padding: 18px;
    border-radius: 8px;
    color: white;
    box-shadow: 0 2px 6px rgba(0,0,0,0.08);
  }

  .summary-title {
    font-size: 12px;
    opacity: 0.9;
  }

  .summary-value {
    font-size: 26px;
    font-weight: 700;
  }

  .table-box {
    background: white;
    padding: 15px;
    border-radius: 8px;
    box-shadow: 0 2px 6px rgba(0,0,0,0.08);
    overflow-x: auto;
  }

  table {
    width: 100%;
    border-collapse: collapse;
  }

  th {
    background: #f0f2f5;
    padding: 12px;
    text-align: left;
    font-weight: 600;
  }

  td {
    padding: 12px;
    border-bottom: 1px solid #eee;
  }

  .status-present {
    background: #4caf50;
    color: white;
    padding: 4px 10px;
    border-radius: 20px;
    font-size: 12px;
    font-weight: 600;
  }

  `;

  const style = document.createElement("style");
  style.id = "attendance-css";
  style.innerHTML = css;
  document.head.appendChild(style);
}
