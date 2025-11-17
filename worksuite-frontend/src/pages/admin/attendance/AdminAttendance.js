import React, { useState } from "react";

export default function AdminAttendance() {
  const [date, setDate] = useState("");
  const [search, setSearch] = useState("");
  const [attendance, setAttendance] = useState([]); // EMPTY LIST (REAL DATA WILL COME FROM API)

  return (
    <div style={styles.container}>
      
      {/* Header */}
      <h2 style={styles.title}>📅 Attendance</h2>

      {/* Filters */}
      <div style={styles.filters}>
        <div>
          <label style={styles.label}>Select Date:</label>
          <input
            type="date"
            style={styles.input}
            value={date}
            onChange={(e) => setDate(e.target.value)}
          />
        </div>

        <div>
          <label style={styles.label}>Search Employee:</label>
          <input
            type="text"
            placeholder="Search..."
            style={styles.input}
            value={search}
            onChange={(e) => setSearch(e.target.value)}
          />
        </div>

        <button style={styles.filterBtn}>Filter</button>
      </div>

      {/* Attendance Table */}
      <table style={styles.table}>
        <thead>
          <tr>
            <th>Employee</th>
            <th>Check-in</th>
            <th>Check-out</th>
            <th>Total Hours</th>
            <th>Status</th>
          </tr>
        </thead>

        <tbody>
          {/* If no data */}
          {attendance.length === 0 ? (
            <tr>
              <td
                colSpan="5"
                style={{ textAlign: "center", padding: "20px", color: "#777" }}
              >
                No attendance records found
              </td>
            </tr>
          ) : (
            /* When data is fetched from API */
            attendance.map((att, i) => (
              <tr key={i}>
                <td>{att.employee}</td>
                <td>{att.checkIn}</td>
                <td>{att.checkOut}</td>
                <td>{att.hours}</td>
                <td>
                  <span
                    style={{
                      ...styles.badge,
                      background:
                        att.status === "Present"
                          ? "#00c853"
                          : att.status === "Absent"
                          ? "#e53935"
                          : att.status === "Half Day"
                          ? "#ffb300"
                          : "#0288d1",
                    }}
                  >
                    {att.status}
                  </span>
                </td>
              </tr>
            ))
          )}
        </tbody>
      </table>

      {/* Pagination */}
      <div style={styles.pagination}>
        <button style={styles.pageBtn}>Previous</button>
        <span style={styles.currentPage}>1</span>
        <button style={styles.pageBtn}>Next</button>
      </div>
    </div>
  );
}

/* ---------- STYLES ---------- */

const styles = {
  container: {
    background: "#fff",
    padding: "20px",
    borderRadius: "10px",
    boxShadow: "0 2px 8px rgba(0,0,0,0.1)",
  },

  title: {
    fontSize: "22px",
    marginBottom: "20px",
  },

  filters: {
    display: "flex",
    alignItems: "center",
    gap: "20px",
    marginBottom: "20px",
  },

  label: {
    fontSize: "14px",
    marginRight: "10px",
  },

  input: {
    padding: "6px",
    borderRadius: "4px",
    border: "1px solid #ccc",
    width: "150px",
  },

  filterBtn: {
    padding: "8px 16px",
    background: "#0288d1",
    color: "#fff",
    border: "none",
    borderRadius: "5px",
    cursor: "pointer",
  },

  table: {
    width: "100%",
    borderCollapse: "collapse",
  },

  badge: {
    padding: "5px 10px",
    borderRadius: "12px",
    color: "#fff",
    fontSize: "12px",
  },

  pagination: {
    marginTop: "20px",
    display: "flex",
    justifyContent: "flex-end",
    gap: "10px",
  },

  pageBtn: {
    padding: "6px 12px",
    border: "1px solid #ccc",
    background: "#fff",
    borderRadius: "4px",
    cursor: "pointer",
  },

  currentPage: {
    padding: "6px 12px",
    background: "#ff7043",
    color: "#fff",
    borderRadius: "4px",
  },
};
