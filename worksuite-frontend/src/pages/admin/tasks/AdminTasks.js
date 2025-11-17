import React, { useState } from "react";

export default function AdminTasks() {
  const [search, setSearch] = useState("");

  // Dummy Task Data (Replace with backend API)
  const tasks = [
    {
      id: 501,
      title: "Design Homepage UI",
      assignedTo: "Priya Sharma",
      deadline: "22 Jan, 2024",
      priority: "High",
      status: "In Progress",
    },
    {
      id: 502,
      title: "API Integration",
      assignedTo: "John Mathew",
      deadline: "26 Jan, 2024",
      priority: "Medium",
      status: "Pending",
    },
    {
      id: 503,
      title: "Testing & QA",
      assignedTo: "Michael Rey",
      deadline: "10 Feb, 2024",
      priority: "Low",
      status: "Completed",
    },
  ];

  const filtered = tasks.filter(
    (t) =>
      t.title.toLowerCase().includes(search.toLowerCase()) ||
      t.assignedTo.toLowerCase().includes(search.toLowerCase()) ||
      t.status.toLowerCase().includes(search.toLowerCase()) ||
      t.priority.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div style={styles.container}>
      
      {/* Header */}
      <div style={styles.header}>
        <h2 style={styles.title}>📝 Tasks</h2>
        <button style={styles.addButton}>Add New Task +</button>
      </div>

      {/* Controls */}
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

      {/* Tasks Table */}
      <table style={styles.table}>
        <thead>
          <tr>
            <th>ID</th>
            <th>Task Title</th>
            <th>Assigned To</th>
            <th>Deadline</th>
            <th>Priority</th>
            <th>Status</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>
          {filtered.map((task) => (
            <tr key={task.id}>
              <td>{task.id}</td>

              <td>
                <span style={styles.link}>{task.title}</span>
              </td>

              <td>{task.assignedTo}</td>
              <td>{task.deadline}</td>

              <td>
                <span
                  style={{
                    ...styles.badge,
                    background:
                      task.priority === "High"
                        ? "#e53935"
                        : task.priority === "Medium"
                        ? "#ffb300"
                        : "#00bfa5",
                  }}
                >
                  {task.priority}
                </span>
              </td>

              <td>
                <span
                  style={{
                    ...styles.badge,
                    background:
                      task.status === "Completed"
                        ? "#00c853"
                        : task.status === "In Progress"
                        ? "#0288d1"
                        : "#ff7043",
                  }}
                >
                  {task.status}
                </span>
              </td>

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

/* ---------------- STYLES ---------------- */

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
  },

  title: {
    margin: 0,
    fontSize: "22px",
  },

  addButton: {
    padding: "10px 16px",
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
    fontWeight: "bold",
  },

  badge: {
    padding: "5px 10px",
    borderRadius: "12px",
    color: "#fff",
    fontSize: "12px",
  },

  editBtn: {
    background: "#1976d2",
    border: "none",
    padding: "6px 10px",
    color: "#fff",
    borderRadius: "4px",
    marginRight: "5px",
    cursor: "pointer",
  },

  deleteBtn: {
    background: "#e53935",
    border: "none",
    padding: "6px 10px",
    color: "#fff",
    borderRadius: "4px",
    cursor: "pointer",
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
    borderRadius: "4px",
    background: "#fff",
  },

  currentPage: {
    padding: "6px 12px",
    background: "#ff7043",
    color: "#fff",
    borderRadius: "4px",
  },
};
