// src/pages/admin/employees/AdminEmployees.js
import React, { useEffect, useState } from "react";
import adminService from "../../../services/adminService";
import Swal from "sweetalert2";

export default function AdminEmployees() {
  const [employees, setEmployees] = useState([]);
  const [search, setSearch] = useState("");
  const [entries, setEntries] = useState(10);
  const [page, setPage] = useState(1);

  // Add modal state
  const [showAddModal, setShowAddModal] = useState(false);
  const [newEmployee, setNewEmployee] = useState({
    name: "",
    email: "",
    user_role: "",
  });

  // Edit modal state
  const [showEditModal, setShowEditModal] = useState(false);
  const [editEmployee, setEditEmployee] = useState({
    id: "",
    name: "",
    email: "",
  useruser_role: "",
  });

  useEffect(() => {
    loadEmployees();
  }, []);

  const loadEmployees = async () => {
    try {
      const res = await adminService.getEmployees();
      // Expecting res.data to be an array of employees
      setEmployees(res.data || []);
    } catch (err) {
      console.error("Error loading employees:", err);
      Swal.fire("Error", "Failed to load employees", "error");
    }
  };

  // Add employee
  const handleAddEmployee = async (e) => {
    e.preventDefault();
    try {
      await adminService.addEmployee(newEmployee);
      Swal.fire({ icon: "success", title: "Employee added", timer: 1300, showConfirmButton: false });
      setShowAddModal(false);
      setNewEmployee({ name: "", email: "", user_user_role: "" });
      loadEmployees();
    } catch (err) {
      console.error(err);
      Swal.fire("Error", err?.response?.data?.message || "Add failed", "error");
    }
  };

  // Update employee
  const handleUpdateEmployee = async (e) => {
    e.preventDefault();
    try {
      console.log("Updating employee:", editEmployee);

      await adminService.updateEmployee(editEmployee.id, editEmployee);
      Swal.fire({ icon: "success", title: "Employee updated", timer: 1300, showConfirmButton: false });
      setShowEditModal(false);
      loadEmployees();
    } catch (err) {
      console.error(err);
      Swal.fire("Error", err?.response?.data?.message || "Update failed", "error");
    }
  };

  // Delete employee
  const handleDeleteEmployee = (id) => {
    Swal.fire({
      title: "Are you sure?",
      text: "This will permanently delete the employee.",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#d33",
      cancelButtonColor: "#3085d6",
      confirmButtonText: "Yes, delete",
    }).then(async (result) => {
      if (result.isConfirmed) {
        try {
          await adminService.deleteEmployee(id);
          Swal.fire("Deleted", "Employee removed", "success");
          loadEmployees();
        } catch (err) {
          console.error(err);
          Swal.fire("Error", "Delete failed", "error");
        }
      }
    });
  };

  // Filtering & pagination (client-side)
  const filtered = employees.filter(
    (u) =>
      u.name?.toLowerCase().includes(search.toLowerCase()) ||
      u.email?.toLowerCase().includes(search.toLowerCase()) ||
      String(u.id).includes(search)
  );

  const start = (page - 1) * entries;
  const paginated = filtered.slice(start, start + entries);
  const totalPages = Math.max(1, Math.ceil(filtered.length / entries));

  return (
    <div style={styles.page}>
      <h2 style={styles.title}>Employees</h2>

      {/* Top row */}
      <div style={styles.topRow}>
        <div style={{ display: "flex", gap: 10 }}>
          <button style={styles.addBtn} onClick={() => setShowAddModal(true)}>
            Add New Employee +
          </button>
          <div style={styles.entriesWrap}>
            <span>Show</span>
            <select
              value={entries}
              onChange={(e) => {
                setEntries(Number(e.target.value));
                setPage(1);
              }}
              style={styles.select}
            >
              <option value={5}>5</option>
              <option value={10}>10</option>
              <option value={25}>25</option>
              <option value={50}>50</option>
            </select>
            <span>entries</span>
          </div>
        </div>

        <div style={styles.searchBox}>
          <input
            placeholder="Search by name, email or id..."
            value={search}
            onChange={(e) => {
              setSearch(e.target.value);
              setPage(1);
            }}
            style={styles.searchInput}
          />
        </div>
      </div>

      {/* Table */}
      <div style={{ overflowX: "auto" }}>
        <table style={styles.table}>
          <thead>
            <tr>
              <th style={styles.th}>Id</th>
              <th style={styles.th}>Name</th>
              <th style={styles.th}>Email</th>
              <th style={styles.th}>user_role</th>
              <th style={styles.th}>Created At</th>
              <th style={styles.th}>Action</th>
            </tr>
          </thead>
          <tbody>
            {paginated.map((emp) => (
              <tr key={emp.id} style={styles.tr}>
                <td style={styles.td}>{emp.id}</td>
                <td style={styles.tdName}>{emp.name}</td>
                <td style={styles.td}>{emp.email}</td>
                <td style={styles.td}>{emp.useruser_role || "—"}</td>
                <td style={styles.td}>{emp.createdAt || "—"}</td>
                <td style={styles.td}>
                  <button
                    style={styles.iconBtn}
                    onClick={() => {
                      setEditEmployee({
                        id: emp.id,
                        name: emp.name || "",
                        email: emp.email || "",
                        user_role: emp.useruser_role || "",
                      });
                      setShowEditModal(true);
                    }}
                    title="Edit"
                  >
                    ✎
                  </button>

                  <button
                    style={{ ...styles.iconBtn, background: "#dc3545", color: "#fff" }}
                    onClick={() => handleDeleteEmployee(emp.id)}
                    title="Delete"
                  >
                    ✕
                  </button>
                </td>
              </tr>
            ))}

            {paginated.length === 0 && (
              <tr>
                <td colSpan={6} style={{ padding: 20, textAlign: "center", color: "#666" }}>
                  No employees found.
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </div>

      {/* Pagination */}
      <div style={styles.paginationWrap}>
        <button style={styles.pageBtn} onClick={() => setPage(Math.max(1, page - 1))} disabled={page === 1}>
          Previous
        </button>

        <span style={styles.pageInfo}>
          Page {page} of {totalPages}
        </span>

        <button style={styles.pageBtn} onClick={() => setPage(Math.min(totalPages, page + 1))} disabled={page === totalPages}>
          Next
        </button>
      </div>

      {/* ---------- Add Modal (plain html modal) ---------- */}
      {showAddModal && (
        <div style={modalStyles.overlay}>
          <div style={modalStyles.modal}>
            <h3 style={{ marginTop: 0 }}>Add New Employee</h3>
            <form onSubmit={handleAddEmployee}>
              <label style={modalStyles.label}>Name</label>
              <input
                style={modalStyles.input}
                name="name"
                value={newEmployee.name}
                onChange={(e) => setNewEmployee({ ...newEmployee, name: e.target.value })}
                required
              />

              <label style={modalStyles.label}>Email</label>
              <input
                style={modalStyles.input}
                name="email"
                type="email"
                value={newEmployee.email}
                onChange={(e) => setNewEmployee({ ...newEmployee, email: e.target.value })}
                required
              />

              <label style={modalStyles.label}>user_role</label>
              <input
                style={modalStyles.input}
                name="user_role"
                value={newEmployee.useruser_role}
                onChange={(e) => setNewEmployee({ ...newEmployee, user_role: e.target.value })}
                placeholder="ADMIN / EMPLOYEE / CLIENT"
              />

              <div style={{ display: "flex", justifyContent: "flex-end", gap: 10, marginTop: 16 }}>
                <button type="button" onClick={() => setShowAddModal(false)} style={modalStyles.cancel}>
                  Cancel
                </button>
                <button type="submit" style={modalStyles.save}>
                  Save
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {/* ---------- Edit Modal ---------- */}
      {showEditModal && (
        <div style={modalStyles.overlay}>
          <div style={modalStyles.modal}>
            <h3 style={{ marginTop: 0 }}>Edit Employee</h3>
            <form onSubmit={handleUpdateEmployee}>
              <label style={modalStyles.label}>Name</label>
              <input
                style={modalStyles.input}
                name="name"
                value={editEmployee.name}
                onChange={(e) => setEditEmployee({ ...editEmployee, name: e.target.value })}
                required
              />

              <label style={modalStyles.label}>Email</label>
              <input
                style={modalStyles.input}
                name="email"
                type="email"
                value={editEmployee.email}
                onChange={(e) => setEditEmployee({ ...editEmployee, email: e.target.value })}
                required
              />

              <label style={modalStyles.label}>user_role</label>
              <input
                style={modalStyles.input}
                name="user_role"
                value={editEmployee.useruser_role}
                onChange={(e) => setEditEmployee({ ...editEmployee, user_role: e.target.value })}
              />

              <div style={{ display: "flex", justifyContent: "flex-end", gap: 10, marginTop: 16 }}>
                <button type="button" onClick={() => setShowEditModal(false)} style={modalStyles.cancel}>
                  Cancel
                </button>
                <button type="submit" style={modalStyles.save}>
                  Update
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
}

/* ---------- Styles ---------- */
const styles = {
  page: { padding: 20, background: "#f6f7fb", minHeight: "100vh" },
  title: { marginBottom: 16 },

  topRow: { display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: 12 },
  addBtn: { padding: "8px 12px", background: "#1e90ff", color: "#fff", border: "none", borderRadius: 6, cursor: "pointer" },

  entriesWrap: { display: "flex", alignItems: "center", gap: 8 },
  select: { padding: 6, borderRadius: 6, border: "1px solid #ccc" },

  searchBox: {},
  searchInput: { padding: 8, borderRadius: 6, border: "1px solid #ccc", minWidth: 240 },

  table: { width: "100%", borderCollapse: "collapse", background: "#fff", borderRadius: 6, overflow: "hidden", marginTop: 12 },
  th: { padding: 12, textAlign: "left", background: "#eef1f7", borderBottom: "1px solid #eee" },
  tr: { borderBottom: "1px solid #eee" },
  td: { padding: 12, verticalAlign: "middle" },
  tdName: { padding: 12, color: "#007bff" },

  actionCell: {},

  iconBtn: { border: "none", background: "#ffc107", padding: "6px 8px", borderRadius: 6, marginRight: 8, cursor: "pointer" },

  paginationWrap: { display: "flex", justifyContent: "center", alignItems: "center", gap: 12, marginTop: 16 },
  pageBtn: { padding: "6px 12px", borderRadius: 6, border: "1px solid #ccc", cursor: "pointer" },
  pageInfo: { color: "#333" },
};

/* ---------- Modal styles ---------- */
const modalStyles = {
  overlay: {
    position: "fixed",
    inset: 0,
    background: "rgba(0,0,0,0.45)",
    display: "flex",
    justifyContent: "center",
    alignItems: "center",
    zIndex: 9999,
  },
  modal: {
    width: 520,
    background: "#fff",
    padding: 20,
    borderRadius: 8,
    boxShadow: "0 8px 28px rgba(0,0,0,0.2)",
  },
  label: { display: "block", marginTop: 12, fontWeight: 600 },
  input: { width: "100%", padding: 10, borderRadius: 6, border: "1px solid #ccc", marginTop: 6 },
  cancel: { padding: "8px 14px", background: "#777", color: "#fff", border: "none", borderRadius: 6, cursor: "pointer" },
  save: { padding: "8px 14px", background: "#1e90ff", color: "#fff", border: "none", borderRadius: 6, cursor: "pointer" },
};
