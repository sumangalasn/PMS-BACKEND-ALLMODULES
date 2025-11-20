import React, { useState, useEffect } from "react";
import adminService from "../../../services/adminService";

export default function Payments() {
  const [payments, setPayments] = useState([]);
  const [showForm, setShowForm] = useState(false);
  const [isEdit, setIsEdit] = useState(false);
  const [search, setSearch] = useState("");

  const [paymentForm, setPaymentForm] = useState({
    invoiceNumber: "",
    amount: "",
    paidOn: "",
    status: "COMPLETE",
    notes: ""
  });

  // Load all payments
  const loadPayments = async () => {
    try {
      const res = await adminService.getPayments();
      setPayments(res.data);
    } catch (err) {
      console.error("Error fetching payments:", err);
    }
  };

  useEffect(() => {
    loadPayments();
  }, []);

  // Open Add Form
  const openAddForm = () => {
    setIsEdit(false);
    setPaymentForm({
      invoiceNumber: "",
      amount: "",
      paidOn: "",
      status: "COMPLETE",
      notes: ""
    });
    setShowForm(true);
  };

  // Open Edit Form (with confirmation)
  const openEditForm = (payment) => {
    if (window.confirm("Do you want to edit this payment?")) {
      setIsEdit(true);
      setPaymentForm(payment);
      setShowForm(true);
    }
  };

  // Save or Update Payment
  const handleSave = async () => {
    try {
      if (isEdit) {
        await adminService.updatePayment(paymentForm.id, paymentForm);
      } else {
        await adminService.addPayment(paymentForm);
      }

      setShowForm(false);
      loadPayments();
    } catch (err) {
      console.error("Error saving payment:", err);
    }
  };

  // Delete Payment (with confirmation)
  const handleDelete = async (id) => {
    if (!window.confirm("Are you sure you want to delete this payment?")) return;

    try {
      await adminService.deletePayment(id);
      loadPayments();
    } catch (err) {
      console.error("Delete failed:", err);
    }
  };

  // Search filter
  const filtered = payments.filter(
    (p) =>
      p.invoiceNumber.toLowerCase().includes(search.toLowerCase()) ||
      p.amount.toString().includes(search)
  );

  return (
    <div style={{ padding: "20px" }}>
      <h3>Payments</h3>

      <button onClick={openAddForm} style={styles.addBtn}>+ Add Payment</button>

      <input
        placeholder="Search..."
        style={styles.search}
        value={search}
        onChange={(e) => setSearch(e.target.value)}
      />

      <table style={styles.table}>
        <thead>
          <tr>
            <th>Invoice #</th>
            <th>Amount</th>
            <th>Paid On</th>
            <th>Status</th>
            <th>Notes</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>
          {filtered.map((p) => (
            <tr key={p.id}>
              <td>{p.invoiceNumber}</td>
              <td>₹{p.amount}</td>
              <td>{p.paidOn}</td>
              <td>{p.status}</td>
              <td>{p.notes}</td>
              <td>
                <button style={styles.editBtn} onClick={() => openEditForm(p)}>✎</button>
                <button style={styles.deleteBtn} onClick={() => handleDelete(p.id)}>✕</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {showForm && (
        <div style={styles.modal}>
          <div style={styles.modalContent}>
            <h3>{isEdit ? "Edit Payment" : "Add Payment"}</h3>

            <input
              placeholder="Invoice Number"
              style={styles.input}
              value={paymentForm.invoiceNumber}
              onChange={(e) => setPaymentForm({ ...paymentForm, invoiceNumber: e.target.value })}
            />

            <input
              placeholder="Amount"
              style={styles.input}
              value={paymentForm.amount}
              onChange={(e) => setPaymentForm({ ...paymentForm, amount: e.target.value })}
            />

            <input
              type="date"
              style={styles.input}
              value={paymentForm.paidOn}
              onChange={(e) => setPaymentForm({ ...paymentForm, paidOn: e.target.value })}
            />

            <select
              style={styles.input}
              value={paymentForm.status}
              onChange={(e) => setPaymentForm({ ...paymentForm, status: e.target.value })}
            >
              <option value="COMPLETE">COMPLETE</option>
              <option value="PENDING">PENDING</option>
              <option value="FAILED">FAILED</option>
            </select>

            <input
              placeholder="Notes"
              style={styles.input}
              value={paymentForm.notes}
              onChange={(e) => setPaymentForm({ ...paymentForm, notes: e.target.value })}
            />

            <button style={styles.saveBtn} onClick={handleSave}>
              {isEdit ? "Update" : "Save"}
            </button>
            <button style={styles.closeBtn} onClick={() => setShowForm(false)}>Close</button>
          </div>
        </div>
      )}
    </div>
  );
}

const styles = {
  addBtn: {
    background: "#28a745",
    padding: "8px 12px",
    color: "#fff",
    borderRadius: "5px",
    border: "none",
    cursor: "pointer",
    marginBottom: "10px",
  },
  search: {
    float: "right",
    padding: "8px",
  },
  table: {
    width: "100%",
    borderCollapse: "collapse",
    background: "#fff",
    marginTop: "20px",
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
    width: "320px",
    borderRadius: "6px",
  },
  input: {
    width: "100%",
    padding: "8px",
    margin: "8px 0",
    borderRadius: "5px",
    border: "1px solid #ccc",
  },
  saveBtn: {
    width: "100%",
    background: "#28a745",
    color: "#fff",
    padding: "10px",
    borderRadius: "5px",
    border: "none",
  },
  closeBtn: {
    width: "100%",
    background: "#e74c3c",
    color: "#fff",
    padding: "10px",
    borderRadius: "5px",
    border: "none",
    marginTop: "10px",
  },
};
