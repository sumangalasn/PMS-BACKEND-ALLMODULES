import React, { useEffect, useState } from "react";
import adminService from "../../../services/adminService";
import Swal from "sweetalert2";

export default function AdminEstimates() {
  const [estimates, setEstimates] = useState([]);
  const [filtered, setFiltered] = useState([]);
  const [search, setSearch] = useState("");

  const [showForm, setShowForm] = useState(false);
  const [editing, setEditing] = useState(null);

  // Form fields (UPDATED)
  const emptyForm = {
    clientName: "",
    totalAmount: "",
    validTill: "",
    status: "WAITING",
  };

  const [form, setForm] = useState(emptyForm);

  // Load Estimates
  const loadEstimates = async () => {
    try {
      const res = await adminService.getEstimates();
      const data = res.data || [];
      setEstimates(data);
      setFiltered(data);
    } catch (e) {
      Swal.fire("Error", "Failed to load estimates", "error");
    }
  };

  useEffect(() => {
    loadEstimates();
  }, []);

  // Search Filter
  useEffect(() => {
    const f = estimates.filter((e) =>
      e.clientName?.toLowerCase().includes(search.toLowerCase())
    );
    setFiltered(f);
  }, [search, estimates]);

  // Open Create Modal
  const openCreate = () => {
    setForm(emptyForm);
    setEditing(null);
    setShowForm(true);
  };

  // Open Edit Modal (UPDATED)
  const openEdit = (item) => {
    setEditing(item);
    setForm({
      clientName: item.clientName,
      totalAmount: item.totalAmount,
      validTill: item.validTill?.split("T")[0],
      status: item.status,
    });
    setShowForm(true);
  };

  // Delete Estimate
  const deleteEstimate = async (id) => {
    const ok = await Swal.fire({
      title: "Delete Estimate?",
      icon: "warning",
      showCancelButton: true,
      confirmButtonText: "Delete",
    });

    if (ok.isConfirmed) {
      try {
        await adminService.deleteEstimate(id);
        Swal.fire("Deleted", "Estimate removed", "success");
        loadEstimates();
      } catch {
        Swal.fire("Error", "Delete failed", "error");
      }
    }
  };

  // Save Create/Edit (UPDATED)
  const submitForm = async (e) => {
    e.preventDefault();

    try {
      if (editing) {
        await adminService.updateEstimate(editing.id, form);
        Swal.fire("Updated", "Estimate updated", "success");
      } else {
        await adminService.addEstimate(form);
        Swal.fire("Created", "Estimate added", "success");
      }

      setShowForm(false);
      loadEstimates();
    } catch {
      Swal.fire("Error", "Save failed", "error");
    }
  };

  // Status Badge
  const statusBadge = (status) => {
    if (status === "ACCEPTED")
      return <span className="badge badge-green">ACCEPTED</span>;
    if (status === "WAITING")
      return <span className="badge badge-yellow">WAITING</span>;
    return <span className="badge badge-gray">{status}</span>;
  };

  return (
    <div className="estimates-wrapper">
      <h2>Estimates</h2>

      <button className="btn-create" onClick={openCreate}>
        Create Estimate +
      </button>

      <div className="search-box">
        <label>Search:</label>
        <input
          type="text"
          placeholder="Search client..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />
      </div>

      {/* Estimates Table */}
      <table className="estimate-table">
        <thead>
          <tr>
            <th>Id</th>
            <th>Client</th>
            <th>Total</th>
            <th>Valid Till</th>
            <th>Status</th>
            <th style={{ width: "140px" }}>Action</th>
          </tr>
        </thead>

        <tbody>
          {filtered.map((e) => (
            <tr key={e.id}>
              <td>{e.id}</td>
              <td className="link">{e.clientName}</td>

              {/* UPDATED: totalAmount */}
              <td>{e.totalAmount}</td>

              <td>{e.validTill}</td>
              <td>{statusBadge(e.status)}</td>

              <td className="actions">
                <button className="icon-btn gray">
                  <i className="fa fa-eye"></i>
                </button>

                <button className="icon-btn blue" onClick={() => openEdit(e)}>
                  <i className="fa fa-pencil"></i>
                </button>

                <button
                  className="icon-btn red"
                  onClick={() => deleteEstimate(e.id)}
                >
                  <i className="fa fa-trash"></i>
                </button>
              </td>
            </tr>
          ))}

          {filtered.length === 0 && (
            <tr>
              <td colSpan="6" style={{ textAlign: "center" }}>
                No estimates found
              </td>
            </tr>
          )}
        </tbody>
      </table>

      {/* Modal */}
      {showForm && (
        <div className="modal-bg" onClick={() => setShowForm(false)}>
          <form
            className="modal-box"
            onClick={(e) => e.stopPropagation()}
            onSubmit={submitForm}
          >
            <h3>{editing ? "Edit Estimate" : "Create Estimate"}</h3>

            <label>Client Name *</label>
            <input
              name="clientName"
              value={form.clientName}
              required
              onChange={(e) =>
                setForm({ ...form, clientName: e.target.value })
              }
            />

            <label>Total Amount *</label>
            <input
              name="totalAmount"
              value={form.totalAmount}
              required
              onChange={(e) =>
                setForm({ ...form, totalAmount: e.target.value })
              }
            />

            <label>Valid Till *</label>
            <input
              type="date"
              name="validTill"
              value={form.validTill}
              required
              onChange={(e) =>
                setForm({ ...form, validTill: e.target.value })
              }
            />

            <label>Status</label>
            <select
              name="status"
              value={form.status}
              onChange={(e) => setForm({ ...form, status: e.target.value })}
            >
              <option value="WAITING">WAITING</option>
              <option value="ACCEPTED">ACCEPTED</option>
            </select>

            <div className="modal-actions">
              <button type="submit" className="save-btn">
                Save
              </button>
              <button
                type="button"
                className="cancel-btn"
                onClick={() => setShowForm(false)}
              >
                Cancel
              </button>
            </div>
          </form>
        </div>
      )}

      {/* CSS */}
      <style>{`
        .estimates-wrapper { padding: 20px; }

        .btn-create {
          padding: 8px 14px;
          background: #28a745;
          color: white;
          border:none;
          border-radius:4px;
          margin-bottom:10px;
          cursor:pointer;
        }

        .search-box {
          display:flex;
          align-items:center;
          gap:10px;
          margin-bottom:15px;
        }

        table {
          width:100%;
          border-collapse: collapse;
          background:white;
        }
        th, td {
          padding:10px;
          border:1px solid #eee;
        }

        .link { color:#3498db; cursor:pointer; }

        .icon-btn {
          width:30px;
          height:30px;
          border:none;
          border-radius:50%;
          color:white;
          cursor:pointer;
        }
        .icon-btn.blue { background:#3498db; }
        .icon-btn.red { background:#e74c3c; }
        .icon-btn.gray { background:#7f8c8d; }

        .badge {
          padding:5px 10px;
          border-radius:12px;
          color:white;
          font-size:12px;
        }
        .badge-green { background:#2ecc71; }
        .badge-yellow { background:#f1c40f; color:black; }
        .badge-gray { background:#95a5a6;}

        .modal-bg {
          position:fixed; top:0; left:0;
          width:100%; height:100%;
          background:rgba(0,0,0,0.4);
          display:flex; justify-content:center; align-items:center;
        }
        .modal-box {
          background:white;
          padding:20px;
          width:400px;
          border-radius:8px;
          display:flex;
          flex-direction:column;
          gap:10px;
        }
        .modal-actions {
          display:flex;
          justify-content:flex-end;
          gap:10px;
        }
      `}</style>
    </div>
  );
}
