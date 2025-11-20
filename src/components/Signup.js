import React, { useState } from "react";
import Swal from "sweetalert2";
import authService from "../services/authService";

const styles = {
  container: {
    width: "100%",
    minHeight: "100vh",
    background: "#ecebfd",
    paddingTop: "40px",
    display: "flex",
    flexDirection: "column",
    alignItems: "center",
  },
  card: {
    width: "450px",
    background: "white",
    padding: "30px",
    borderRadius: "12px",
    boxShadow: "0 4px 14px rgba(0,0,0,0.1)",
  },
  title: {
    textAlign: "center",
    fontSize: "24px",
    marginBottom: "20px",
  },
  label: { marginTop: "12px", display: "block", fontWeight: "600" },
  input: {
    width: "100%",
    padding: "12px",
    marginTop: "5px",
    borderRadius: "6px",
    border: "1px solid #ccc",
  },
  button: {
    width: "100%",
    padding: "14px",
    background: "linear-gradient(90deg,#5d5fdf,#8b5cf6)",
    border: "none",
    color: "white",
    marginTop: "20px",
    borderRadius: "6px",
    cursor: "pointer",
  },
  loginText: { textAlign: "center", marginTop: 15 },
  banner: {
    width: "100%",
    padding: "30px",
    marginTop: "30px",
    background: "linear-gradient(90deg,#5d5fdf,#8b5cf6)",
    textAlign: "center",
  }
};

export default function Signup() {
  const [form, setForm] = useState({
    fullName: "",
    username: "",
    email: "",
    password: "",
    role: "",
  });

  const [error, setError] = useState("");

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");

    try {
      await authService.signup(form);

      // ⭐ SweetAlert2 Success Popup
      Swal.fire({
        title: "Signup Successful!",
        text: "Redirecting to login...",
        icon: "success",
        timer: 1500,
        showConfirmButton: false
      });

      // Redirect after popup
      setTimeout(() => {
        window.location.href = "/login";
      }, 1500);

    } catch (err) {
      console.error(err);
      setError(err?.response?.data?.message || "Signup failed. Try again.");
    }
  };

  return (
    <div style={styles.container}>
      <div style={styles.card}>
        <h2 style={styles.title}>Create Your Account</h2>

        {error && <p style={{ color: "red" }}>{error}</p>}

        <form onSubmit={handleSubmit}>
          <label style={styles.label}>Full Name</label>
          <input
            name="fullName"
            value={form.fullName}
            onChange={handleChange}
            style={styles.input}
            required
          />

          <label style={styles.label}>Username</label>
          <input
            name="username"
            value={form.username}
            onChange={handleChange}
            style={styles.input}
            required
          />

          <label style={styles.label}>Email</label>
          <input
            type="email"
            name="email"
            value={form.email}
            onChange={handleChange}
            style={styles.input}
          />

          <label style={styles.label}>Password</label>
          <input
            type="password"
            name="password"
            value={form.password}
            onChange={handleChange}
            style={styles.input}
            required
          />

          <label style={styles.label}>Role</label>
          <select
            name="role"
            value={form.role}
            onChange={handleChange}
            style={styles.input}
            required
          >
            <option value="">Select Role</option>
            <option value="ADMIN">Admin</option>
            <option value="EMPLOYEE">Employee</option>
            <option value="CLIENT">Client</option>
          </select>

          <button type="submit" style={styles.button}>
            Sign Up
          </button>
        </form>

        <p style={styles.loginText}>
          Already have an account? <a href="/login">Login</a>
        </p>
      </div>

      <div style={styles.banner}>
        <h2 style={{ color: "#fff", margin: 0 }}>Join Us Today!</h2>
      </div>
    </div>
  );
}
