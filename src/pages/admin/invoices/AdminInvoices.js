import React, { useEffect, useState } from "react";
import adminService from "../../../services/adminService";
import Swal from "sweetalert2";

export default function AdminInvoices() {
  const [invoices, setInvoices] = useState([]);
  const [filtered, setFiltered] = useState([]);
  const [search, setSearch] = useState("");

  const [showForm, setShowForm] = useState(false);
  const [editing, setEditing] = useState(null);

  // Pagination
  const [page, setPage] = useState(1);
  const perPage = 10;

  // Form fields
  const emptyForm = {
    invoiceNumber: "",
    projectName: "",
    total: "",
    issueDate: "",
    status: "UNPAID",
  };

  const [form, setForm] = useState(emptyForm);

  // Load Invoices
  const loadInvoices = async () => {
    try {
      const res = await adminService.getInvoices();
      const data = res.data || [];
      setInvoices(data);
      setFiltered(data);
    } catch (e) {
      Swal.fire("Error", "Failed to load invoices", "error");
    }
  };

  useEffect(() => {
    loadInvoices();
  }, []);

  // Search Filter
  useEffect(() => {
    const f = invoices.filter(
      (i) =>
        i.invoiceNumber?.toString().includes(search) ||
        i.projectName?.toLowerCase().includes(search.toLowerCase())
    );
    setFiltered(f);
  }, [search, invoices]);

  // Open Create Modal
  const openCreate = () => {
    setForm(emptyForm);
    setEditing(null);
    setShowForm(true);
  };

  // Open Edit Modal
  const openEdit = (item) => {
    setEditing(item);
    setForm({
      invoiceNumber: item.invoiceNumber,
      projectName: item.projectName,
      total: item.total,
      issueDate: item.issueDate?.split("T")[0],
      status: item.status,
    });
    setShowForm(true);
  };

  // Delete Invoice
  const deleteInvoice = async (id) => {
    const ok = await Swal.fire({
      title: "Delete Invoice?",
      icon: "warning",
      showCancelButton: true,
      confirmButtonText: "Delete",
    });

    if (ok.isConfirmed) {
      try {
        await adminService.deleteInvoice(id);
        Swal.fire("Deleted", "Invoice removed", "success");
        loadInvoices();
      } catch {
        Swal.fire("Error", "Delete failed", "error");
      }
    }
  };

  // View Invoice
  const viewInvoice = (item) => {
    Swal.fire({
      title: `Invoice #${item.invoiceNumber}`,
      html: `
        <div style="text-align:left;">
          <strong>Project:</strong> ${item.projectName}<br>
          <strong>Total:</strong> $${item.total}<br>
          <strong>Issue Date:</strong> ${item.issueDate}<br>
          <strong>Status:</strong> ${item.status}<br>
        </div>
      `,
      icon: "info",
    });
  };

  // Submit Form
  const submitForm = async (e) => {
    e.preventDefault();

    try {
      if (editing) {
        await adminService.updateInvoice(editing.id, form);
        Swal.fire("Updated", "Invoice updated", "success");
      } else {
        await adminService.addInvoice(form);
        Swal.fire("Created", "Invoice added", "success");
      }

      setShowForm(false);
      loadInvoices();
    } catch {
      Swal.fire("Error", "Save failed", "error");
    }
  };

  // Status Badge UI
  const statusBadge = (status) => {
    if (status === "PAID")
      return <span className="badge badge-green">PAID</span>;
    return <span className="badge badge-red">UNPAID</span>;
  };

  // Pagination Data
  const startIndex = (page - 1) * perPage;
  const paginated = filtered.slice(startIndex, startIndex + perPage);

  return (
    <div className="invoice-wrapper">
      <h2>Invoices</h2>

      {/* Add Invoice Button */}
      <button className="btn-create" onClick={openCreate}>
        Add New Invoice +
      </button>

      {/* Search */}
      <div className="search-box">
        <label>Search:</label>
        <input
          type="text"
          placeholder="Search invoice..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />
      </div>

      {/* Invoice Table */}
      <table className="invoice-table">
        <thead>
          <tr>
            <th>Id</th>
            <th>Invoice #</th>
            <th>Project</th>
            <th>Total</th>
            <th>Issue Date</th>
            <th>Status</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>
          {paginated.map((i) => (
            <tr key={i.id}>
              <td>{i.id}</td>
              <td>{i.invoiceNumber}</td>
              <td className="link">{i.projectName}</td>
              <td>${i.total}</td>
              <td>{i.issueDate}</td>
              <td>{statusBadge(i.status)}</td>

              <td className="actions">
                <button className="icon-btn gray" onClick={() => viewInvoice(i)}>
                  <i className="fa fa-eye"></i>
                </button>

                <button className="icon-btn blue" onClick={() => openEdit(i)}>
                  <i className="fa fa-pencil"></i>
                </button>

                <button
                  className="icon-btn red"
                  onClick={() => deleteInvoice(i.id)}
                >
                  <i className="fa fa-trash"></i>
                </button>
              </td>
            </tr>
          ))}

          {filtered.length === 0 && (
            <tr>
              <td colSpan="7" style={{ textAlign: "center" }}>
                No invoices found
              </td>
            </tr>
          )}
        </tbody>
      </table>

      {/* Pagination */}
      <div className="pagination">
        <button disabled={page === 1} onClick={() => setPage(page - 1)}>
          Previous
        </button>
        <span>{page}</span>
        <button
          disabled={startIndex + perPage >= filtered.length}
          onClick={() => setPage(page + 1)}
        >
          Next
        </button>
      </div>

      {/* MODAL - Create/Edit */}
      {showForm && (
        <div className="modal-bg" onClick={() => setShowForm(false)}>
          <form
            className="modal-box"
            onClick={(e) => e.stopPropagation()}
            onSubmit={submitForm}
          >
            <h3>{editing ? "Edit Invoice" : "Add New Invoice"}</h3>

            <label>Invoice Number *</label>
            <input
              name="invoiceNumber"
              value={form.invoiceNumber}
              required
              onChange={(e) =>
                setForm({ ...form, invoiceNumber: e.target.value })
              }
            />

            <label>Project Name *</label>
            <input
              name="projectName"
              value={form.projectName}
              required
              onChange={(e) =>
                setForm({ ...form, projectName: e.target.value })
              }
            />

            <label>Total *</label>
            <input
              name="total"
              value={form.total}
              required
              onChange={(e) => setForm({ ...form, total: e.target.value })}
            />

            <label>Issue Date *</label>
            <input
              type="date"
              name="issueDate"
              value={form.issueDate}
              required
              onChange={(e) =>
                setForm({ ...form, issueDate: e.target.value })
              }
            />

            <label>Status</label>
            <select
              name="status"
              value={form.status}
              onChange={(e) => setForm({ ...form, status: e.target.value })}
            >
              <option value="UNPAID">UNPAID</option>
              <option value="PAID">PAID</option>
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
        .invoice-wrapper { padding: 20px; }
        .btn-create {
          padding: 8px 14px;
          background: #28a745;
          color:white;
          border:none;
          border-radius:4px;
          margin-bottom:10px;
          cursor:pointer;
        }

        .search-box { margin-bottom:10px; display:flex; gap:10px; }

        table { width:100%; border-collapse:collapse; background:white; }
        th, td { padding:10px; border:1px solid #eee; }

        .link { color:#3498db; cursor:pointer; }

        .icon-btn {
          width:30px; height:30px;
          border:none; cursor:pointer;
          border-radius:50%; color:white;
        }
        .icon-btn.blue { background:#3498db; }
        .icon-btn.red { background:#e74c3c; }
        .icon-btn.gray { background:#7f8c8d; }

        .badge { padding:5px 10px; border-radius:12px; color:white; font-size:12px; }
        .badge-green { background:#2ecc71; }
        .badge-red { background:#e74c3c; }

        .pagination { margin-top:10px; display:flex; gap:10px; align-items:center; }

        .modal-bg {
          position:fixed; inset:0;
          background:rgba(0,0,0,0.4);
          display:flex; justify-content:center; align-items:center;
        }
        .modal-box {
          background:white; padding:20px; border-radius:8px; width:400px;
          display:flex; flex-direction:column; gap:10px;
        }
        .save-btn { background:#28a745; color:white; padding:8px 14px; border:none; border-radius:4px; }
        .cancel-btn { background:#e74c3c; color:white; padding:8px 14px; border:none; border-radius:4px; }
      `}</style>
    </div>
  );
}
