import React from "react";

export default function AdminDashboard() {
  return (
    <div style={styles.container}>

      {/* -------- TOP STATS ROW -------- */}
      <div style={styles.row}>
        {StatCard("TOTAL CLIENTS", "2", "🧑‍💼")}
        {StatCard("TOTAL EMPLOYEES", "51", "👨‍🔧")}
        {StatCard("TOTAL PROJECTS", "1", "📦")}
        {StatCard("TOTAL PAID INVOICES", "3", "📄")}
      </div>

      {/* -------- SECOND STATS ROW -------- */}
      <div style={styles.row}>
        {StatCard("TOTAL HOURS LOGGED", "17", "⏱️")}
        {StatCard("TOTAL PENDING TASKS", "2", "⚠️")}
        {StatCard("TOTAL COMPLETED TASKS", "1", "✔️")}
        {StatCard("TODAY ATTENDANCE", "15.69%", "%")}
      </div>

      {/* -------- TICKETS ROW -------- */}
      <div style={styles.row}>
        {StatCard("RESOLVED TICKETS", "1", "🟩")}
        {StatCard("UNRESOLVED TICKETS", "1", "🟥")}
      </div>

      {/* -------- WEATHER + FEEDBACK + EARNINGS -------- */}
      <div style={styles.widgetsRow}>
        
        {/* WEATHER */}
        <div style={styles.weatherBox}>
          <h1 style={{ fontSize: "42px", margin: 0 }}>30°C</h1>
          <p style={{ margin: "8px 0" }}>Foggy</p>
          <p style={{ margin: "6px 0" }}>Foggy until this afternoon.</p>
          <p style={{ marginTop: "10px", opacity: 0.8 }}>November 02</p>
        </div>

        {/* FEEDBACK */}
        <div style={styles.feedbackBox}>
          <h3 style={{ color: "#fff" }}>Client Feedback</h3>
          <p style={{ color: "#ccc" }}>
            "Obcaecati doloremque consectetur, dolore..."
          </p>
          <div style={{ marginTop: "12px", color: "#fff" }}>
            <strong>Client Name</strong> — Test Project
          </div>
        </div>

        {/* EARNINGS CHART (SVG DUMMY) */}
        <div style={styles.chartBox}>
          <h3>Recent Earnings</h3>

          <svg width="100%" height="150">
            <polyline
              fill="none"
              stroke="#e74c3c"
              strokeWidth="3"
              points="0,80 80,60 150,100 220,130 300,150"
            />
          </svg>
        </div>

      </div>
    </div>
  );
}

/* --------------------------------------- */
/* -------- COMPONENT FOR EACH BOX ------- */
/* --------------------------------------- */
function StatCard(title, value, icon) {
  return (
    <div style={styles.card}>
      <div style={styles.icon}>{icon}</div>
      <div style={styles.title}>{title}</div>
      <div style={styles.value}>{value}</div>
    </div>
  );
}

/* --------------------------------------- */
/* ---------------- STYLES --------------- */
/* --------------------------------------- */
const styles = {
  container: {
    padding: "20px",
    background: "#f5f6fa",
    minHeight: "100vh",
  },

  /* ROW OF 4 CARDS */
  row: {
    display: "flex",
    gap: "20px",
    marginBottom: "20px",
  },

  /* CARD STYLE */
  card: {
    flex: 1,
    background: "#fff",
    padding: "20px",
    borderRadius: "8px",
    boxShadow: "0 2px 6px rgba(0,0,0,0.1)",
  },

  icon: {
    fontSize: "26px",
    marginBottom: "10px",
  },

  title: {
    fontSize: "13px",
    color: "#777",
    textTransform: "uppercase",
  },

  value: {
    fontSize: "28px",
    fontWeight: "bold",
    marginTop: "5px",
  },

  /* LARGE WIDGETS (BOTTOM ROW) */
  widgetsRow: {
    display: "grid",
    gridTemplateColumns: "1fr 1fr 1fr",
    gap: "20px",
    marginTop: "20px",
  },

  weatherBox: {
    background: "#e74c3c",
    color: "#fff",
    padding: "30px",
    borderRadius: "10px",
  },

  feedbackBox: {
    background: "#222",
    padding: "30px",
    borderRadius: "10px",
    color: "#fff",
  },

  chartBox: {
    background: "#fff",
    padding: "20px",
    borderRadius: "10px",
    boxShadow: "0 2px 6px rgba(0,0,0,0.1)",
  },
};
