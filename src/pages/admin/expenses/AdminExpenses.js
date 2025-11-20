import React, { useState, useEffect } from "react";
import adminService from "../../../services/adminService";

export default function AdminExpenses() {
  const [expenses, setExpenses] = useState([]);
  const [showForm, setShowForm] = useState(false);
  const [isEdit, setIsEdit] = useState(false);
  const [search, setSearch] = useState("");

  const [expenseForm, setExpenseForm] = useState({
    title: "",
    description: "",
    amount: "",
    category: "",
    expenseDate: "",
    paidBy: "",
    paymentMode: "",
    status: "PENDING",
    notes: ""
  });

  // Load expenses
  const loadExpenses = async () => {
    try {
      const res = await adminService.getExpenses();
      setExpenses(res.data);
    } catch (error) {
      console.error("Failed to load:", error);
    }
  };

  useEffect(() => {
    loadExpenses();
  }, []);

  // Open Add Form
  const openAddForm = () => {
    setIsEdit(false);
    setExpenseForm({
      title: "",
      description: "",
      amount: "",
      category: "",
      expenseDate: "",
      paidBy: "",
      paymentMode: "",
      status: "PENDING",
      notes: ""
    });
    setShowForm(true);
  };

  // Open Edit Form
  const openEditForm = (exp) => {
    if (window.confirm("Edit this expense?")) {
      setIsEdit(true);
      setExpenseForm(exp);
      setShowForm(true);
    }
  };

  // Save/Add Expense
  const handleSave = async () => {
    try {
      if (isEdit) {
        await adminService.updateExpense(expenseForm.id, expenseForm);
      } else {
        await adminService.addExpense(expenseForm);
      }
      setShowForm(false);
      loadExpenses();
    } catch (error) {
      console.error("Save failed:", error);
    }
  };

  // Delete Expense
  const handleDelete = async (id) => {
    if (!window.confirm("Delete this expense?")) return;
    try {
      await adminService.deleteExpense(id);
      loadExpenses();
    } catch (error) {
      console.error("Delete failed:", error);
    }
  };

  // Search Filter (SAFE)
  const filtered = expenses.filter((e) => {
    const s = search.toLowerCase();
    return (
      (e.title && e.title.toLowerCase().includes(s)) ||
      (e.description && e.description.toLowerCase().includes(s)) ||
      (e.category && e.category.toLowerCase().includes(s)) ||
      (e.paidBy && e.paidBy.toLowerCase().includes(s)) ||
      (e.paymentMode && e.paymentMode.toLowerCase().includes(s))
    );
  });

  return (
    <div style={{ padding: "20px" }}>
      <h3>Expenses</h3>

      <button onClick={openAddForm} style={styles.addBtn}>
        + Add Expense
      </button>

      <input
        placeholder="Search..."
        style={styles.search}
        value={search}
        onChange={(e) => setSearch(e.target.value)}
      />

      <table style={styles.table}>
        <thead>
          <tr>
            <th>ID</th>
            <th>Title</th>
            <th>Amount</th>
            <th>Category</th>
            <th>Expense Date</th>
            <th>Paid By</th>
            <th>Payment Mode</th>
            <th>Status</th>
            <th>Action</th>
          </tr>
        </thead>

        <tbody>
          {filtered.map((e) => (
            <tr key={e.id}>
              <td>{e.id}</td>
              <td>{e.title}</td>
              <td>${e.amount}</td>
              <td>{e.category}</td>
              <td>{e.expenseDate}</td>
              <td>{e.paidBy}</td>
              <td>{e.paymentMode}</td>
              <td><span style={styles.badge(e.status)}>{e.status}</span></td>

              <td>
                <button style={styles.editBtn} onClick={() => openEditForm(e)}>✎</button>
                <button style={styles.deleteBtn} onClick={() => handleDelete(e.id)}>✕</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {/* Popup Form */}
      {showForm && (
        <div style={styles.modal}>
          <div style={styles.modalContent}>
            <h3>{isEdit ? "Edit Expense" : "Add Expense"}</h3>

            <input
              style={styles.input}
              placeholder="Title"
              value={expenseForm.title}
              onChange={(e) => setExpenseForm({ ...expenseForm, title: e.target.value })}
            />

            <input
              style={styles.input}
              placeholder="Description"
              value={expenseForm.description}
              onChange={(e) => setExpenseForm({ ...expenseForm, description: e.target.value })}
            />

            <input
              style={styles.input}
              placeholder="Amount"
              value={expenseForm.amount}
              onChange={(e) => setExpenseForm({ ...expenseForm, amount: e.target.value })}
            />

            <input
              style={styles.input}
              placeholder="Category"
              value={expenseForm.category}
              onChange={(e) => setExpenseForm({ ...expenseForm, category: e.target.value })}
            />

            <input
              type="date"
              style={styles.input}
              value={expenseForm.expenseDate}
              onChange={(e) => setExpenseForm({ ...expenseForm, expenseDate: e.target.value })}
            />

            <input
              style={styles.input}
              placeholder="Paid By"
              value={expenseForm.paidBy}
              onChange={(e) => setExpenseForm({ ...expenseForm, paidBy: e.target.value })}
            />

            <input
              style={styles.input}
              placeholder="Payment Mode"
              value={expenseForm.paymentMode}
              onChange={(e) => setExpenseForm({ ...expenseForm, paymentMode: e.target.value })}
            />

            <select
              style={styles.input}
              value={expenseForm.status}
              onChange={(e) => setExpenseForm({ ...expenseForm, status: e.target.value })}
            >
              <option value="APPROVED">APPROVED</option>
              <option value="PENDING">PENDING</option>
              <option value="REJECTED">REJECTED</option>
            </select>

            <textarea
              style={styles.input}
              placeholder="Notes"
              value={expenseForm.notes}
              onChange={(e) => setExpenseForm({ ...expenseForm, notes: e.target.value })}
            />

            <button style={styles.saveBtn} onClick={handleSave}>
              {isEdit ? "Update" : "Save"}
            </button>

            <button style={styles.closeBtn} onClick={() => setShowForm(false)}>
              Close
            </button>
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
  badge: (status) => ({
    padding: "5px 10px",
    borderRadius: "5px",
    color: "#fff",
    background:
      status === "APPROVED"
        ? "#2ecc71"
        : status === "REJECTED"
        ? "#e74c3c"
        : "#f1c40f",
  }),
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
    width: "350px",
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
