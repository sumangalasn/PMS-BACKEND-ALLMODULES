import React, { useState } from "react";

export default function AdminInvoices() {
  const [search, setSearch] = useState("");

  // Dummy invoice data (Replace with API)
  const invoices = [
    {
      id: "INV-001",
      client: "Abhinav Client",
      total: "$1,200",
      status: "Paid",
      issueDate: "10 Jan, 2024",
      dueDate: "20 Jan, 2024",
    },
    {
      id: "INV-002",
      client: "Juliet Sawyer",
      total: "$2,500",
      status: "Unpaid",
      issueDate: "15 Jan, 2024",
      dueDate: "25 Jan, 2024",
    },
    {
      id: "INV-003",
      client: "Andrews LLC",
      total: "$900",
      status: "Partially Paid",
      issueDate: "05 Feb, 2024",
      dueDate: "15 Feb, 2024",
    },
  ];

  const filtered = invoices.filter(
    (inv) =>
      inv.id.toLowerCase().includes(search.toLowerCase()) ||
      inv.client.toLowerCase().includes(search.toLowerCase()) ||
      inv.status.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div style={styles.container}>

      {/* PAGE HEADER */}
      <div style={styles.header}>
        <h2 style={styles.title}>📄 Invoices</h2>
        <button style={styles.addButton}>Add New Invoice +</button>
      </div>

      {/* FILTER SECTION */}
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

      {/* INVOICE TABLE */}
      <table style={styles.table}>
        <thead>
          <tr>
            <th>Invoice #</th>
            <th>Client</th>
            <th>Total</th>
            <th>Status</th>
            <th>Issue Date</th>
            <th>Due Date</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>
          {filtered.map((inv) => (
            <tr key={inv.id}>
              <td>{inv.id}</td>
              <td style={styles.link}>{inv.client}</td>
              <td>{inv.total}</td>

              {/* STATUS BADGE */}
              <td>
                <span
                  style={{
                    ...styles.badge,
                    background:
                      inv.status === "Paid"
                        ? "#00c853"
                        : inv.status === "Unpaid"
                        ? "#e53935"
                        : "#ffb300",
                  }}
                >
                  {inv.status}
                </span>
              </td>

              <td>{inv.issueDate}</td>
              <td>{inv.dueDate}</td>

              <td>
                <button style={styles.viewBtn}>👁️</button>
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

/* ---------- STYLES ---------- */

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
    fontWeight: "bold",
  },

  badge: {
    padding: "4px 10px",
    borderRadius: "12px",
    color: "#fff",
    fontSize: "12px",
  },

  viewBtn: {
    background: "#4caf50",
    border: "none",
    padding: "6px 10px",
    color: "#fff",
    borderRadius: "4px",
    marginRight: "5px",
    cursor: "pointer",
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
