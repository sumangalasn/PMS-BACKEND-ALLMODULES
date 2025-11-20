import React, { useEffect, useState } from "react";
import adminService from "../../../services/adminService";

export default function AdminTimeLogs() {
  const [projects, setProjects] = useState([]);
  const [timeLogs, setTimeLogs] = useState([]);
  const [search, setSearch] = useState("");

  // filters
  const [filters, setFilters] = useState({
    startDate: "",
    endDate: "",
    projectId: "",
  });

  // form state
  const [showForm, setShowForm] = useState(false);
  const [isEdit, setIsEdit] = useState(false);
  const [form, setForm] = useState({
    id: null,
    projectId: "",
    startTime: "",
    endTime: "",
    memo: "",
  });

  // load projects for dropdown
  const loadProjects = async () => {
    try {
      const res = await adminService.getProjects();
      setProjects(res.data || []);
    } catch (err) {
      console.error("Failed to load projects", err);
    }
  };

  // load time logs with filters
  const loadTimeLogs = async () => {
    if (!filters.startDate || !filters.endDate) {
      alert("Please select start and end date.");
      return;
    }

    try {
      const res = await adminService.getTimeLogs({
        startDate: filters.startDate,
        endDate: filters.endDate,
        projectId: filters.projectId || null,
      });
      setTimeLogs(res.data || []);
    } catch (err) {
      console.error("Failed to load time logs", err);
    }
  };

  useEffect(() => {
    loadProjects();
    // Optionally set default date range (last 7 days, etc.)
  }, []);

  // Apply button
  const handleApply = () => {
    loadTimeLogs();
  };

  // Open Add form
  const openAddForm = () => {
    setIsEdit(false);
    setForm({
      id: null,
      projectId: filters.projectId || "",
      startTime: "",
      endTime: "",
      memo: "",
    });
    setShowForm(true);
  };

  // Open Edit form
  const openEditForm = (log) => {
    if (!window.confirm("Do you want to edit this time log?")) return;

    setIsEdit(true);
    setForm({
      id: log.id,
      projectId: log.projectId,
      // convert to datetime-local format if possible
      startTime: log.startTime
        ? new Date(log.startTime).toISOString().slice(0, 16)
        : "",
      endTime: log.endTime
        ? new Date(log.endTime).toISOString().slice(0, 16)
        : "",
      memo: log.memo || "",
    });
    setShowForm(true);
  };

  // Save (Add / Update)
  const handleSave = async () => {
    if (!form.projectId || !form.startTime || !form.endTime) {
      alert("Project, Start Time and End Time are required.");
      return;
    }

    const payload = {
      projectId: form.projectId,
      startTime: form.startTime,
      endTime: form.endTime,
      memo: form.memo,
    };

    try {
      if (isEdit && form.id) {
        await adminService.updateTimeLog(form.id, payload);
      } else {
        await adminService.addTimeLog(payload);
      }

      setShowForm(false);
      loadTimeLogs();
    } catch (err) {
      console.error("Failed to save time log", err);
    }
  };

  // Delete
  const handleDelete = async (id) => {
    if (!window.confirm("Are you sure you want to delete this time log?"))
      return;

    try {
      await adminService.deleteTimeLog(id);
      loadTimeLogs();
    } catch (err) {
      console.error("Failed to delete", err);
    }
  };

  // filter table by search
  const filteredLogs = timeLogs.filter((log) => {
    const s = search.toLowerCase();
    return (
      (log.projectName && log.projectName.toLowerCase().includes(s)) ||
      (log.memo && log.memo.toLowerCase().includes(s))
    );
  });

  // helper to format datetime from backend
  const formatDateTime = (value) => {
    if (!value) return "";
    try {
      return new Date(value).toLocaleString();
    } catch {
      return value;
    }
  };

  return (
    <div style={{ padding: "20px" }}>
      <h3>Time Logs</h3>

      {/* Filter Section */}
      <div style={styles.filterBox}>
        <div style={styles.filterRow}>
          <div style={styles.filterItem}>
            <label style={styles.label}>Select Date Range</label>
            <div style={{ display: "flex", alignItems: "center", gap: 8 }}>
              <input
                type="date"
                style={styles.input}
                value={filters.startDate}
                onChange={(e) =>
                  setFilters({ ...filters, startDate: e.target.value })
                }
              />
              <span>to</span>
              <input
                type="date"
                style={styles.input}
                value={filters.endDate}
                onChange={(e) =>
                  setFilters({ ...filters, endDate: e.target.value })
                }
              />
            </div>
          </div>

          <div style={styles.filterItem}>
            <label style={styles.label}>Select Project</label>
            <select
              style={styles.input}
              value={filters.projectId}
              onChange={(e) =>
                setFilters({ ...filters, projectId: e.target.value })
              }
            >
              <option value="">All Projects</option>
              {projects.map((p) => (
                <option key={p.id} value={p.id}>
                  {p.name || p.title || `Project ${p.id}`}
                </option>
              ))}
            </select>
          </div>

          <div style={styles.filterItem}>
            <button style={styles.applyBtn} onClick={handleApply}>
              ✔ Apply
            </button>
          </div>
        </div>
      </div>

      {/* Top actions */}
      <div style={{ margin: "15px 0", display: "flex", justifyContent: "space-between" }}>
        <button style={styles.addBtn} onClick={openAddForm}>
          + Add Time Log
        </button>

        <input
          placeholder="Search..."
          style={styles.search}
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />
      </div>

      {/* Time Logs Table */}
      <table style={styles.table}>
        <thead>
          <tr>
            <th>Id</th>
            <th>Project</th>
            <th>Start Time</th>
            <th>End Time</th>
            <th>Total Hours</th>
            <th>Memo</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          {filteredLogs.map((log) => (
            <tr key={log.id}>
              <td>{log.id}</td>
              <td>{log.projectName || `Project ${log.projectId}`}</td>
              <td>{formatDateTime(log.startTime)}</td>
              <td>{formatDateTime(log.endTime)}</td>
              <td>{log.totalHours}</td>
              <td>{log.memo}</td>
              <td>
                <button
                  style={styles.editBtn}
                  onClick={() => openEditForm(log)}
                >
                  ✎
                </button>
                <button
                  style={styles.deleteBtn}
                  onClick={() => handleDelete(log.id)}
                >
                  ✕
                </button>
              </td>
            </tr>
          ))}
          {filteredLogs.length === 0 && (
            <tr>
              <td colSpan="7" style={{ textAlign: "center", padding: 20 }}>
                No time logs found.
              </td>
            </tr>
          )}
        </tbody>
      </table>

      {/* Simple “Showing X entries” text */}
      <div style={{ marginTop: 10, fontSize: 12 }}>
        Showing 1 to {filteredLogs.length} of {filteredLogs.length} entries
      </div>

      {/* Pagination placeholder (visual only) */}
      <div style={{ marginTop: 10, textAlign: "right" }}>
        <button style={styles.pageBtn} disabled>
          Previous
        </button>
        <button style={{ ...styles.pageBtn, background: "#e74c3c", color: "#fff" }}>
          1
        </button>
        <button style={styles.pageBtn} disabled>
          Next
        </button>
      </div>

      {/* Add/Edit Modal */}
      {showForm && (
        <div style={styles.modal}>
          <div style={styles.modalContent}>
            <h3>{isEdit ? "Edit Time Log" : "Add Time Log"}</h3>

            <label style={styles.label}>Project</label>
            <select
              style={styles.input}
              value={form.projectId}
              onChange={(e) =>
                setForm({ ...form, projectId: e.target.value })
              }
            >
              <option value="">Select Project</option>
              {projects.map((p) => (
                <option key={p.id} value={p.id}>
                  {p.name || p.title || `Project ${p.id}`}
                </option>
              ))}
            </select>

            <label style={styles.label}>Start Time</label>
            <input
              type="datetime-local"
              style={styles.input}
              value={form.startTime}
              onChange={(e) =>
                setForm({ ...form, startTime: e.target.value })
              }
            />

            <label style={styles.label}>End Time</label>
            <input
              type="datetime-local"
              style={styles.input}
              value={form.endTime}
              onChange={(e) =>
                setForm({ ...form, endTime: e.target.value })
              }
            />

            <label style={styles.label}>Memo</label>
            <textarea
              style={{ ...styles.input, minHeight: 60 }}
              value={form.memo}
              onChange={(e) =>
                setForm({ ...form, memo: e.target.value })
              }
            />

            <button style={styles.saveBtn} onClick={handleSave}>
              {isEdit ? "Update" : "Save"}
            </button>
            <button
              style={styles.closeBtn}
              onClick={() => setShowForm(false)}
            >
              Close
            </button>
          </div>
        </div>
      )}
    </div>
  );
}

const styles = {
  filterBox: {
    background: "#f7f7f7",
    padding: "15px",
    borderRadius: "6px",
  },
  filterRow: {
    display: "flex",
    gap: "20px",
    alignItems: "flex-end",
    flexWrap: "wrap",
  },
  filterItem: {
    display: "flex",
    flexDirection: "column",
  },
  label: {
    fontSize: "12px",
    marginBottom: "4px",
  },
  input: {
    padding: "6px 8px",
    borderRadius: "4px",
    border: "1px solid #ccc",
  },
  applyBtn: {
    marginTop: "18px",
    padding: "8px 16px",
    background: "#27ae60",
    color: "#fff",
    border: "none",
    borderRadius: "4px",
    cursor: "pointer",
  },
  addBtn: {
    padding: "8px 12px",
    background: "#28a745",
    color: "#fff",
    borderRadius: "5px",
    border: "none",
    cursor: "pointer",
  },
  search: {
    padding: "8px",
    borderRadius: "4px",
    border: "1px solid #ccc",
  },
  table: {
    width: "100%",
    borderCollapse: "collapse",
    background: "#fff",
    marginTop: "10px",
  },
  editBtn: {
    background: "#3498db",
    border: "none",
    padding: "6px",
    color: "#fff",
    marginRight: "5px",
    borderRadius: "4px",
    cursor: "pointer",
  },
  deleteBtn: {
    background: "#e74c3c",
    border: "none",
    padding: "6px",
    color: "#fff",
    borderRadius: "4px",
    cursor: "pointer",
  },
  pageBtn: {
    padding: "4px 10px",
    marginLeft: "4px",
    borderRadius: "4px",
    border: "1px solid #ccc",
    background: "#fff",
    cursor: "pointer",
  },
  modal: {
    position: "fixed",
    top: 0,
    left: 0,
    width: "100%",
    height: "100%",
    background: "rgba(0,0,0,0.4)",
    display: "flex",
    justifyContent: "center",
    alignItems: "center",
  },
  modalContent: {
    background: "#fff",
    padding: "20px",
    width: "360px",
    borderRadius: "6px",
  },
  saveBtn: {
    width: "100%",
    background: "#28a745",
    color: "#fff",
    padding: "10px",
    borderRadius: "5px",
    border: "none",
    marginTop: "10px",
  },
  closeBtn: {
    width: "100%",
    background: "#e74c3c",
    color: "#fff",
    padding: "10px",
    borderRadius: "5px",
    border: "none",
    marginTop: "8px",
  },
};
