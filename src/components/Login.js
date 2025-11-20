import React, { useState } from "react";
import Swal from "sweetalert2";
import authService from "../services/authService";

export default function Login() {
  const [form, setForm] = useState({ username: "", password: "" });
  const [error, setError] = useState("");

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");

    try {
      const res = await authService.login(form);

      const { token, role } = res.data;

      localStorage.setItem("token", token);
      localStorage.setItem("role", role);

      // ⭐ SweetAlert2 success popup
      Swal.fire({
        title: "Login Successful!",
        text: "Redirecting to your dashboard...",
        icon: "success",
        timer: 1500,
        showConfirmButton: false
      });

      // ⭐ Redirect based on role
      setTimeout(() => {
        if (role === "ADMIN") window.location.href = "/admin";
        else if (role === "EMPLOYEE") window.location.href = "/employee";
        else if (role === "CLIENT") window.location.href = "/client";
        else window.location.href = "/";
      }, 1500);

    } catch (err) {
      // ❌ SweetAlert error popup
      Swal.fire({
        title: "Login Failed",
        text: err?.response?.data?.message || "Invalid username or password",
        icon: "error"
      });

      setError(err?.response?.data?.message || "Invalid username or password");
    }
  };

  return (
    <div style={styles.page}>
      <div style={styles.card}>
        <h1 style={styles.title}>Welcome Back!</h1>
        <p style={styles.subtitle}>Login to your account</p>

        {error && <p style={styles.error}>{error}</p>}

        <form onSubmit={handleSubmit}>
          <label style={styles.label}>Username</label>
          <input
            name="username"
            value={form.username}
            onChange={handleChange}
            style={styles.input}
            placeholder="Enter your username"
            required
          />

          <label style={styles.label}>Password</label>
          <input
            name="password"
            type="password"
            value={form.password}
            onChange={handleChange}
            style={styles.input}
            placeholder="Enter your password"
            required
          />

          <button type="submit" style={styles.button}>
            Login
          </button>
        </form>

        <p style={styles.smallText}>
          Don’t have an account?{" "}
          <a href="/signup" style={styles.link}>Sign Up</a>
        </p>
      </div>

      <div style={styles.bottomBanner}>
        <h2 style={{ color: "#fff" }}>Dashboard PMS</h2>
      </div>
    </div>
  );
}

const styles = {
  page: {
    width: "100%",
    minHeight: "100vh",
    background: "linear-gradient(135deg, #635bff, #8b5cf6)",
    paddingTop: 40,
    display: "flex",
    flexDirection: "column",
    alignItems: "center",
  },
  card: {
    width: 420,
    background: "#fff",
    padding: 30,
    borderRadius: 12,
    boxShadow: "0 4px 16px rgba(0,0,0,0.15)",
  },
  title: { fontSize: 28, fontWeight: 700, marginBottom: 10 },
  subtitle: { color: "#666" },
  input: {
    width: "100%",
    padding: 12,
    border: "1px solid #ccc",
    borderRadius: 8,
    marginTop: 5,
  },
  label: { marginTop: 12, fontWeight: 600 },
  button: {
    width: "100%",
    padding: 14,
    marginTop: 20,
    background: "linear-gradient(90deg, #5d5fdf, #8b5cf6)",
    color: "#fff",
    border: "none",
    borderRadius: 8,
    cursor: "pointer",
  },
  smallText: { textAlign: "center", marginTop: 12 },
  link: { color: "#5d5fdf", fontWeight: 600 },
  error: { color: "red", marginBottom: 10 },
  bottomBanner: {
    width: "100%",
    marginTop: 40,
    padding: 25,
    textAlign: "center",
    background: "linear-gradient(90deg, #5d5fdf, #8b5cf6)",
  },
};
