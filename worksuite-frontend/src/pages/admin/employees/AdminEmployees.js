import React, { useState } from "react";

export default function AdminEmployees() {
  const [search, setSearch] = useState("");

  // Dummy employee data (Replace with API)
  const employees = [
    {
      id: 21,
      name: "John Mathew",
      email: "johnmathew@company.com",
      role: "Developer",
      status: "Active",
      createdAt: "12 Jan, 2024",
    },
    {
      id: 22,
      name: "Priya Sharma",
      email: "priya.sharma@company.com",
      role: "Designer",
      status: "Active",
      createdAt: "21 Jan, 2024",
    },
    {
      id: 23,
      name: "Michael Rey",
      email: "michaelrey@company.com",
      role: "Project Manager",
      status: "Inactive",
      createdAt: "15 Feb, 2024",
    },
  ];

  const filtered = employees.filter(
    (e) =>
      e.name.toLowerCase().includes(search.toLowerCase()) ||
      e.email.toLowerCase().includes(search.toLowerCase()) ||
      e.role.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div style={styles.container}>
      {/* Header */}
      <div style={styles.header}>
        <h2 style={styles.title}>👨‍💼 Employees</h2>
        <button style={styles.addButton}>Add New Employee +</button>
      </div>

      {/* Filters Section */}
      <div style={styles.controls}>
        <div>
          Show{" "}
          <select style={styles.select}>
            <option>10</option>
            <option>25</option>
            <option>50</option>
          </select>{" "}
          entries
        </div>

        <div>
          <strong>Search: </strong>
          <input
            style={styles.search}
            value={search}
            onChange={(e) => setSearch(e.target.value)}
          />
        </div>
      </div>

      {/* Table */}
      <table style={styles.table}>
        <thead>
          <tr>
            <th>Id</th>
            <th>Employee Name</th>
            <th>Email</th>
            <th>Role</th>
            <th>Status</th>
            <th>Created At</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>
          {filtered.map((emp) => (
            <tr key={emp.id}>
              <td>{emp.id}</td>

              <td>
                <span style={styles.link}>{emp.name}</span>
              </td>

              <td>{emp.email}</td>
              <td>{emp.role}</td>

              <td>
                <span
                  style={{
                    padding: "5px 10px",
                    borderRadius: "12px",
                    color: "#fff",
                    background:
                      emp.status === "Active" ? "#00c853" : "#e53935",
                  }}
                >
                  {emp.status}
                </span>
              </td>

              <td>{emp.createdAt}</td>

              <td>
                <button style={styles.editBtn}>✏️</button>
                <button style={styles.deleteBtn}>❌</button>
              </td>
            </tr>
          ))}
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

/* ------------ STYLES ------------- */

const styles = {
  container: {
    background: "#fff",
    padding: "20px",
    borderRadius: "10px",
    boxShadow: "0 2px 8px rgba(0,0,0,0.1)",
  },

  header: {
    display: "flex",
    justifyContent: "space-between",
    marginBottom: "20px",
    alignItems: "center",
  },

  title: {
    margin: 0,
    fontSize: "22px",
  },

  addButton: {
    padding: "10px 18px",
    background: "#00c853",
    border: "none",
    borderRadius: "6px",
    color: "#fff",
    cursor: "pointer",
    fontWeight: "bold",
  },

  controls: {
    display: "flex",
    justifyContent: "space-between",
    marginBottom: "15px",
    fontSize: "14px",
  },

  search: {
    padding: "6px",
    borderRadius: "4px",
    border: "1px solid #ccc",
  },

  select: {
    padding: "6px",
    borderRadius: "4px",
    border: "1px solid #ccc",
  },

  table: {
    width: "100%",
    borderCollapse: "collapse",
  },

  link: {
    color: "#0288d1",
    cursor: "pointer",
  },

  editBtn: {
    background: "#1976d2",
    color: "#fff",
    border: "none",
    padding: "6px 10px",
    borderRadius: "4px",
    marginRight: "6px",
    cursor: "pointer",
  },

  deleteBtn: {
    background: "#e53935",
    color: "#fff",
    border: "none",
    padding: "6px 10px",
    borderRadius: "4px",
    cursor: "pointer",
  },

  pagination: {
    marginTop: "20px",
    display: "flex",
    justifyContent: "flex-end",
    alignItems: "center",
    gap: "10px",
  },

  pageBtn: {
    padding: "6px 12px",
    borderRadius: "4px",
    border: "1px solid #ccc",
    background: "#fff",
    cursor: "pointer",
  },

  currentPage: {
    padding: "6px 12px",
    background: "#ff7043",
    color: "#fff",
    borderRadius: "4px",
  },
};
