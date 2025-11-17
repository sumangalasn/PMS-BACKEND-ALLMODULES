import React, { useEffect, useState } from "react";
import adminService from "../../../services/adminService";
import Swal from "sweetalert2";

export default function AdminClients() {
  const [clients, setClients] = useState([]);
  const [search, setSearch] = useState("");
  const [entries, setEntries] = useState(10);
  const [page, setPage] = useState(1);

  // ---------- Add Modal ----------
  const [showAddModal, setShowAddModal] = useState(false);
  const [newClient, setNewClient] = useState({
    name: "",
    companyName: "",
    email: "",
  });

  // ---------- Edit Modal ----------
  const [showEditModal, setShowEditModal] = useState(false);
  const [editClient, setEditClient] = useState({
    id: "",
    name: "",
    companyName: "",
    email: "",
  });

  useEffect(() => {
    loadClients();
  }, []);

  const loadClients = async () => {
    try {
      const res = await adminService.getClients();
      setClients(res.data);
    } catch (err) {
      console.error("Error loading clients:", err);
    }
  };

  // --------------------------------
  // ADD CLIENT
  // --------------------------------
  const handleAddClient = async (e) => {
    e.preventDefault();

    try {
      await adminService.addClient(newClient);

      Swal.fire({
        icon: "success",
        title: "Client Added Successfully",
        timer: 1500,
        showConfirmButton: false,
      });

      setShowAddModal(false);
      setNewClient({ name: "", companyName: "", email: "" });
      loadClients();
    } catch (err) {
      Swal.fire({
        icon: "error",
        title: "Add Failed",
        text: err.response?.data?.message || "Server error",
      });
    }
  };

  // --------------------------------
  // EDIT CLIENT
  // --------------------------------
  const handleUpdateClient = async (e) => {
    e.preventDefault();

    try {
      await adminService.updateClient(editClient.id, editClient);

      Swal.fire({
        icon: "success",
        title: "Client Updated Successfully",
        timer: 1500,
        showConfirmButton: false,
      });

      setShowEditModal(false);
      loadClients();
    } catch (err) {
      Swal.fire({
        icon: "error",
        title: "Update Failed",
        text: err.response?.data?.message || "Server error",
      });
    }
  };

  // --------------------------------
  // DELETE CLIENT
  // --------------------------------
  const handleDelete = (id) => {
    Swal.fire({
      title: "Are you sure?",
      text: "You cannot undo this!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#d33",
      cancelButtonColor: "#3085d6",
      confirmButtonText: "Yes, delete it!",
    }).then(async (result) => {
      if (result.isConfirmed) {
        try {
          await adminService.deleteClient(id);
          Swal.fire("Deleted!", "Client removed.", "success");
          loadClients();
        } catch {
          Swal.fire("Error", "Delete failed", "error");
        }
      }
    });
  };

  // --------------------------------
  // Filtering & Pagination
  // --------------------------------
  const filtered = clients.filter(
    (c) =>
      c.name?.toLowerCase().includes(search.toLowerCase()) ||
      c.email?.toLowerCase().includes(search.toLowerCase())
  );

  const start = (page - 1) * entries;
  const paginated = filtered.slice(start, start + entries);
  const totalPages = Math.ceil(filtered.length / entries);

  return (
    <div style={styles.page}>
      <h2 style={styles.title}>Clients</h2>

      {/* Top Options Row */}
      <div style={styles.topRow}>
        <button
          style={styles.addBtn}
          onClick={() => setShowAddModal(true)}
        >
          Add New Client <i className="bi bi-plus-lg"></i>
        </button>

        <div style={styles.searchBox}>
          <span>Search:</span>
          <input
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            style={styles.searchInput}
          />
        </div>
      </div>

      {/* Show entries */}
      <div style={styles.showEntries}>
        <span>Show</span>
        <select
          value={entries}
          onChange={(e) => {
            setEntries(Number(e.target.value));
            setPage(1);
          }}
          style={styles.entriesSelect}
        >
          <option>5</option>
          <option>10</option>
          <option>25</option>
          <option>50</option>
        </select>
        <span>entries</span>
      </div>

      {/* TABLE */}
      <table style={styles.table}>
        <thead>
          <tr>
            <th style={styles.th}>Id</th>
            <th style={styles.th}>Name</th>
            <th style={styles.th}>Company Name</th>
            <th style={styles.th}>Email</th>
            <th style={styles.th}>Created At</th>
            <th style={styles.th}>Action</th>
          </tr>
        </thead>

        <tbody>
          {paginated.map((c) => (
            <tr key={c.id} style={styles.tr}>
              <td style={styles.td}>{c.id}</td>
              <td style={styles.clientName}>{c.name}</td>
              <td style={styles.td}>{c.companyName}</td>
              <td style={styles.td}>{c.email}</td>
              <td style={styles.td}>{c.createdAt}</td>

              <td style={styles.actionTd}>
                <button
                  style={styles.editBtn}
                  onClick={() => {
                    setEditClient(c);
                    setShowEditModal(true);
                  }}
                >
                  <i className="bi bi-pencil-fill"></i>
                </button>

                <button
                  style={styles.deleteBtn}
                  onClick={() => handleDelete(c.id)}
                >
                  <i className="bi bi-x-circle-fill"></i>
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {/* Pagination */}
      <div style={styles.paginationWrap}>
        <button
          disabled={page === 1}
          onClick={() => setPage(page - 1)}
          style={styles.pageBtn}
        >
          Previous
        </button>

        <span style={styles.pageNum}>{page}</span>

        <button
          disabled={page === totalPages}
          onClick={() => setPage(page + 1)}
          style={styles.pageBtn}
        >
          Next
        </button>
      </div>

      {/* ---------- ADD CLIENT MODAL ---------- */}
      {showAddModal && (
        <div style={modalStyles.overlay}>
          <div style={modalStyles.modal}>
            <h3>Add New Client</h3>

            <form onSubmit={handleAddClient}>
              <label style={modalStyles.label}>Client Name</label>
              <input
                name="name"
                value={newClient.name}
                onChange={(e) =>
                  setNewClient({ ...newClient, name: e.target.value })
                }
                style={modalStyles.input}
                required
              />

              <label style={modalStyles.label}>Company Name</label>
              <input
                name="companyName"
                value={newClient.companyName}
                onChange={(e) =>
                  setNewClient({ ...newClient, companyName: e.target.value })
                }
                style={modalStyles.input}
                required
              />

              <label style={modalStyles.label}>Email</label>
              <input
                type="email"
                name="email"
                value={newClient.email}
                onChange={(e) =>
                  setNewClient({ ...newClient, email: e.target.value })
                }
                style={modalStyles.input}
                required
              />

              <div style={modalStyles.btnRow}>
                <button
                  type="button"
                  style={modalStyles.cancel}
                  onClick={() => setShowAddModal(false)}
                >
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

      {/* ---------- EDIT CLIENT MODAL ---------- */}
      {showEditModal && (
        <div style={modalStyles.overlay}>
          <div style={modalStyles.modal}>
            <h3>Edit Client</h3>

            <form onSubmit={handleUpdateClient}>
              <label style={modalStyles.label}>Client Name</label>
              <input
                name="name"
                value={editClient.name}
                onChange={(e) =>
                  setEditClient({ ...editClient, name: e.target.value })
                }
                style={modalStyles.input}
                required
              />

              <label style={modalStyles.label}>Company Name</label>
              <input
                name="companyName"
                value={editClient.companyName}
                onChange={(e) =>
                  setEditClient({ ...editClient, companyName: e.target.value })
                }
                style={modalStyles.input}
                required
              />

              <label style={modalStyles.label}>Email</label>
              <input
                type="email"
                name="email"
                value={editClient.email}
                onChange={(e) =>
                  setEditClient({ ...editClient, email: e.target.value })
                }
                style={modalStyles.input}
                required
              />

              <div style={modalStyles.btnRow}>
                <button
                  type="button"
                  style={modalStyles.cancel}
                  onClick={() => setShowEditModal(false)}
                >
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

/* ---------- STYLES ---------- */
const styles = {
  page: { padding: "20px", background: "#f6f7fb", minHeight: "100vh" },
  title: { marginBottom: "20px" },

  topRow: {
    display: "flex",
    justifyContent: "space-between",
    marginBottom: "20px",
  },

  addBtn: {
    padding: "10px 16px",
    background: "#1e90ff",
    color: "#fff",
    border: "none",
    borderRadius: "6px",
    cursor: "pointer",
  },

  searchBox: { display: "flex", alignItems: "center", gap: 10 },

  searchInput: {
    padding: "6px",
    borderRadius: "4px",
    border: "1px solid #ccc",
  },

  showEntries: {
    marginBottom: 10,
    display: "flex",
    alignItems: "center",
    gap: 8,
  },

  entriesSelect: {
    padding: "5px",
    borderRadius: "4px",
    border: "1px solid #ccc",
  },

  table: {
    width: "100%",
    borderCollapse: "collapse",
    background: "#fff",
    borderRadius: "8px",
    overflow: "hidden",
  },

  th: {
    padding: "12px",
    background: "#eef1f7",
    textAlign: "left",
  },

  tr: { borderBottom: "1px solid #eee" },

  td: { padding: "12px" },

  clientName: { padding: "12px", color: "#007bff", cursor: "pointer" },

  actionTd: { padding: "12px", display: "flex", gap: "10px" },

  editBtn: {
    border: "none",
    background: "#1e90ff",
    color: "white",
    padding: "6px 8px",
    borderRadius: "6px",
    cursor: "pointer",
  },

  deleteBtn: {
    border: "none",
    background: "#dc3545",
    color: "white",
    padding: "6px 8px",
    borderRadius: "6px",
    cursor: "pointer",
  },

  paginationWrap: {
    marginTop: 20,
    display: "flex",
    justifyContent: "center",
    alignItems: "center",
    gap: 10,
  },

  pageBtn: {
    padding: "6px 12px",
    borderRadius: "4px",
    border: "1px solid #ccc",
    cursor: "pointer",
  },

  pageNum: {
    padding: "6px 12px",
    background: "#ff5722",
    color: "#fff",
    borderRadius: "4px",
  },
};

/* ---------- MODAL STYLES ---------- */
const modalStyles = {
  overlay: {
    position: "fixed",
    top: 0,
    left: 0,
    width: "100%",
    height: "100%",
    background: "rgba(0,0,0,0.5)",
    display: "flex",
    justifyContent: "center",
    alignItems: "center",
    zIndex: 9999,
  },
  modal: {
    width: "450px",
    background: "#fff",
    padding: "25px",
    borderRadius: "10px",
    boxShadow: "0 4px 12px rgba(0,0,0,0.2)",
  },
  label: {
    display: "block",
    marginTop: "12px",
    fontWeight: "600",
  },
  input: {
    width: "100%",
    padding: "10px",
    border: "1px solid #ccc",
    borderRadius: "6px",
    marginTop: "5px",
  },
  btnRow: {
    display: "flex",
    justifyContent: "flex-end",
    marginTop: "20px",
    gap: "10px",
  },
  cancel: {
    padding: "8px 16px",
    background: "#777",
    color: "#fff",
    border: "none",
    borderRadius: "6px",
    cursor: "pointer",
  },
  save: {
    padding: "8px 16px",
    background: "#1e90ff",
    color: "#fff",
    border: "none",
    borderRadius: "6px",
    cursor: "pointer",
  },
};
