import React, { useState } from "react";

export default function AdminProjects() {
  const [search, setSearch] = useState("");

  // Dummy Projects Data (replace with API)
  const projects = [
    {
      id: 101,
      name: "Website Redesign",
      client: "Abhinav Client",
      deadline: "30 Jan, 2024",
      status: "In Progress",
      progress: 65,
    },
    {
      id: 102,
      name: "Mobile App",
      client: "Juliet Sawyer",
      deadline: "12 Feb, 2024",
      status: "Completed",
      progress: 100,
    },
    {
      id: 103,
      name: "CRM Development",
      client: "Andrews LLC",
      deadline: "05 Mar, 2024",
      status: "On Hold",
      progress: 20,
    },
  ];

  const filtered = projects.filter(
    (p) =>
      p.name.toLowerCase().includes(search.toLowerCase()) ||
      p.client.toLowerCase().includes(search.toLowerCase()) ||
      p.status.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div style={styles.container}>

      {/* PAGE HEADER */}
      <div style={styles.header}>
        <h2 style={styles.title}>📦 Projects</h2>
        <button style={styles.addButton}>Add New Project +</button>
      </div>

      {/* FILTER BAR */}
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

      {/* PROJECTS TABLE */}
      <table style={styles.table}>
        <thead>
          <tr>
            <th>Id</th>
            <th>Project Name</th>
            <th>Client</th>
            <th>Deadline</th>
            <th>Status</th>
            <th>Progress</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>
          {filtered.map((p) => (
            <tr key={p.id}>
              <td>{p.id}</td>

              <td>
                <span style={styles.link}>{p.name}</span>
              </td>

              <td>{p.client}</td>
              <td>{p.deadline}</td>

              <td>
                <span
                  style={{
                    padding: "5px 10px",
                    borderRadius: "12px",
                    color: "#fff",
                    background:
                      p.status === "Completed"
                        ? "#00c853"
                        : p.status === "In Progress"
                        ? "#0288d1"
                        : "#ff7043",
                  }}
                >
                  {p.status}
                </span>
              </td>

              <td>
                <div style={styles.progressWrapper}>
                  <div
                    style={{
                      ...styles.progressBar,
                      width: `${p.progress}%`,
                      background:
                        p.progress === 100 ? "#00c853" : "#0288d1",
                    }}
                  ></div>
                </div>
                <small>{p.progress}%</small>
              </td>

              <td>
                <button style={styles.editBtn}>✏️</button>
                <button style={styles.deleteBtn}>❌</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {/* PAGINATION */}
      <div style={styles.pagination}>
        <button style={styles.pageBtn}>Previous</button>
        <span style={styles.currentPage}>1</span>
        <button style={styles.pageBtn}>Next</button>
      </div>
    </div>
  );
}

/* ------------------ STYLES ----------------- */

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
    padding: "10px 16px",
    background: "#00c853",
    border: "none",
    borderRadius: "6px",
    color: "#fff",
    fontWeight: "bold",
    cursor: "pointer",
  },

  controls: {
    display: "flex",
    justifyContent: "space-between",
    marginBottom: "15px",
  },

  search: {
    padding: "6px",
    border: "1px solid #ccc",
    borderRadius: "4px",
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

  progressWrapper: {
    width: "100px",
    height: "8px",
    background: "#eee",
    borderRadius: "10px",
    overflow: "hidden",
  },

  progressBar: {
    height: "100%",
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
    cursor: "pointer",
    background: "#fff",
  },

  currentPage: {
    padding: "6px 12px",
    background: "#ff7043",
    color: "#fff",
    borderRadius: "4px",
  },
};
