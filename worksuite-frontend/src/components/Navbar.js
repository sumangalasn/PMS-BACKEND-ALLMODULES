import React from "react";

export default function Navbar() {

  // ---- LOGOUT HANDLER ----
  const handleLogout = () => {
    localStorage.removeItem("token");
    localStorage.removeItem("role");
    localStorage.removeItem("user"); // optional if you store user

    window.location.href = "/login"; // redirect to login page
  };

  return (
    <div style={styles.topbar}>
      
      {/* Left Logo */}
      <div style={styles.left}>
        <div style={styles.logoBox}>
          <div style={styles.logo}>W</div>
          <span style={styles.brand}>worksuite</span>
        </div>
      </div>

      {/* Center Search */}
      <div style={styles.center}>
        <input
          type="text"
          placeholder="Search..."
          style={styles.search}
        />
      </div>

      {/* Right Controls */}
      <div style={styles.right}>
        <span style={styles.loginAs}>Login As Employee →</span>

        <select style={styles.language}>
          <option>English</option>
          <option>Hindi</option>
          <option>Tamil</option>
        </select>

        {/* LOGOUT BUTTON */}
        <button style={styles.logoutBtn} onClick={handleLogout}>
          Logout
        </button>
      </div>
    </div>
  );
}

const styles = {
  topbar: {
    width: "100%",
    height: "60px",
    background: "#E53935",
    display: "flex",
    alignItems: "center",
    padding: "0 20px",
    justifyContent: "space-between",
    color: "white",
    fontFamily: "sans-serif",
    boxSizing: "border-box",
  },

  left: {
    display: "flex",
    alignItems: "center",
  },

  logoBox: {
    display: "flex",
    alignItems: "center",
  },

  logo: {
    width: "32px",
    height: "32px",
    background: "#fff",
    color: "#E53935",
    borderRadius: "4px",
    display: "flex",
    justifyContent: "center",
    alignItems: "center",
    fontWeight: "bold",
    marginRight: "8px",
    fontSize: "18px",
  },

  brand: {
    fontSize: "20px",
    fontWeight: "600",
  },

  center: {
    flex: 1,
    display: "flex",
    justifyContent: "center",
  },

  search: {
    width: "280px",
    padding: "8px",
    borderRadius: "6px",
    border: "none",
    outline: "none",
  },

  right: {
    display: "flex",
    alignItems: "center",
    gap: "15px",
  },

  loginAs: {
    fontSize: "14px",
    opacity: 0.9,
  },

  language: {
    padding: "6px 10px",
    border: "none",
    borderRadius: "4px",
  },

  logoutBtn: {
    background: "#c62828",
    color: "white",
    padding: "8px 14px",
    border: "none",
    borderRadius: "4px",
    cursor: "pointer",
  },
};
