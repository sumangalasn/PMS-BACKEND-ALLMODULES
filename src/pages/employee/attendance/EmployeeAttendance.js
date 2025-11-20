import React, { useEffect, useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";

export default function EmployeeAttendance() {
  const [startDate, setStartDate] = useState("2025-11-01");
  const [endDate, setEndDate] = useState("2025-11-30");

  const [stats, setStats] = useState({
    totalWorkingDays: 0,
    daysPresent: 0,
    daysAbsent: 0,
    daysLate: 0,
    halfDay: 0,
  });

  const [attendanceList, setAttendanceList] = useState([]);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    loadDashboard();
  }, [startDate, endDate]);

  const loadDashboard = async () => {
    try {
      const statsRes = await axios.get(
        `/api/attendance/stats?start=${startDate}&end=${endDate}`
      );

      const listRes = await axios.get(
        `/api/attendance/list?start=${startDate}&end=${endDate}`
      );

      setStats(statsRes.data);
      setAttendanceList(listRes.data);
    } catch (err) {
      toast.error("Failed to load attendance");
    }
  };

  const handleClockIn = async () => {
    setLoading(true);
    try {
      await axios.post(`/api/attendance/clock-in`);
      toast.success("Clocked In!");
      loadDashboard();
    } catch (err) {
      toast.error("Clock In Failed!");
    }
    setLoading(false);
  };

  const handleClockOut = async () => {
    setLoading(true);
    try {
      await axios.post(`/api/attendance/clock-out`);
      toast.success("Clocked Out!");
      loadDashboard();
    } catch (err) {
      toast.error("Clock Out Failed!");
    }
    setLoading(false);
  };

  return (
    <div className="attendance-container">

      {/* INLINE CSS IN SAME FILE */}
      <style>{`
        .attendance-container {
          padding: 25px;
          font-family: "Roboto", sans-serif;
        }

        .attendance-container label {
          font-size: 14px;
          font-weight: bold;
        }

        .attendance-container input[type="date"] {
          padding: 8px 12px;
          border-radius: 6px;
          border: 1px solid #ccc;
          width: 200px;
        }

        .stat-box {
          padding: 20px;
          border-radius: 12px;
          color: white;
          flex: 1;
          text-align: center;
          min-width: 180px;
          box-shadow: 0 2px 4px rgba(0,0,0,0.12);
          transition: 0.2s ease;
        }

        .stat-box:hover {
          transform: translateY(-3px);
        }

        .btn {
          padding: 10px 20px;
          border-radius: 8px !important;
          font-size: 14px;
        }

        .btn-success { background: #34a853 !important; border: none; }
        .btn-danger { background: #ea4335 !important; border: none; }

        .table {
          width: 100%;
          border-collapse: collapse;
          margin-top: 20px;
          background: white;
          border-radius: 10px;
          overflow: hidden;
        }

        .table th, .table td {
          padding: 12px 14px;
          border-bottom: 1px solid #e0e0e0;
        }

        .table thead {
          background: #f1f3f4;
          font-weight: bold;
        }

        .badge {
          padding: 6px 12px;
          border-radius: 20px;
          color: white;
          font-size: 12px;
        }

        .bg-success { background-color: #34a853 !important; }
        .bg-danger { background-color: #ea4335 !important; }

        @media (max-width: 768px) {
          .stat-box { width: 100%; }
          .attendance-container input[type="date"] { width: 100%; }
          .btn { width: 100%; margin-top: 10px; }
        }
      `}</style>

      {/* DATE FILTER */}
      <div>
        <label>Select Date Range</label>
        <div style={{ display: "flex", gap: "10px", marginTop: "8px" }}>
          <input
            type="date"
            className="form-control"
            value={startDate}
            onChange={(e) => setStartDate(e.target.value)}
          />

          <input
            type="date"
            className="form-control"
            value={endDate}
            onChange={(e) => setEndDate(e.target.value)}
          />
        </div>
      </div>

      {/* STATS */}
      <div
        style={{
          display: "flex",
          gap: "20px",
          marginTop: "25px",
          flexWrap: "wrap",
        }}
      >
        <StatBox title="Total Working Days" value={stats.totalWorkingDays} color="#39424E" />
        <StatBox title="Days Present" value={stats.daysPresent} color="#34A853" />
        <StatBox title="Days Absent" value={stats.daysAbsent} color="#4285F4" />
        <StatBox title="Days Late" value={stats.daysLate} color="#EA4335" />
        <StatBox title="Half Day" value={stats.halfDay} color="#FBBC05" />
      </div>

      {/* CLOCK IN / CLOCK OUT */}
      <div style={{ marginTop: "25px" }}>
        <button
          className="btn btn-success"
          onClick={handleClockIn}
          disabled={loading}
        >
          Clock In
        </button>

        <button
          className="btn btn-danger"
          style={{ marginLeft: "10px" }}
          onClick={handleClockOut}
          disabled={loading}
        >
          Clock Out
        </button>
      </div>

      {/* ATTENDANCE TABLE */}
      <div style={{ marginTop: "35px" }}>
        <table className="table table-bordered">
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
            {attendanceList.map((row, idx) => (
              <tr key={idx}>
                <td>{row.date}</td>

                <td>
                  <span
                    className={`badge ${
                      row.status === "Present" ? "bg-success" : "bg-danger"
                    }`}
                  >
                    {row.status}
                  </span>
                </td>

                <td>{row.clockIn || "-"}</td>
                <td>{row.clockOut || "-"}</td>

                <td>
                  <div>Clock In IP: {row.clockInIp || "-"}</div>
                  <div>Clock Out IP: {row.clockOutIp || "-"}</div>
                  <div>Working From: {row.workingFrom || "-"}</div>
                </td>
              </tr>
            ))}

            {attendanceList.length === 0 && (
              <tr>
                <td colSpan="5" className="text-center">
                  No attendance records found
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </div>

    </div>
  );
}

/* STAT BOX COMPONENT */
function StatBox({ title, value, color }) {
  return (
    <div className="stat-box" style={{ background: color }}>
      <h5>{title}</h5>
      <h2>{value}</h2>
    </div>
  );
}
