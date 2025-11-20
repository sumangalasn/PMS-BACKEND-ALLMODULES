import React from "react";
import { Link } from "react-router-dom";

export default function Sidebar({ role }) {
  return (
    <aside style={styles.sidebar}>
      
      {/* Logo Section */}
      <div style={styles.logoBox}>
        <div style={styles.logo}>W</div>
      </div>

      {/* Role Label */}
      <div style={styles.roleBox}>
        <span style={styles.roleText}>
          {role === "admin" && "ADMIN PANEL"}
          {role === "employee" && "EMPLOYEE PANEL"}
          {role === "client" && "CLIENT PANEL"}
        </span>
      </div>

      {/* Menu */}
      <nav>
        <ul style={styles.menu}>

          {/* DASHBOARD */}
          <li style={styles.item}>
            <Link to={`/${role}/dashboard`} style={styles.link}>🏠 Dashboard</Link>
          </li>

          {/* ---------------- ADMIN MENU ---------------- */}
          {role === "admin" && (
            <>
              <li style={styles.item}><Link to="/admin/clients" style={styles.link}>👥 Clients</Link></li>
              <li style={styles.item}><Link to="/admin/employees" style={styles.link}>🧑‍💼 Employees</Link></li>
              <li style={styles.item}><Link to="/admin/attendance" style={styles.link}>🕒 Attendance</Link></li>
              <li style={styles.item}><Link to="/admin/projects" style={styles.link}>📁 Projects</Link></li>
              <li style={styles.item}><Link to="/admin/task-calendar" style={styles.link}>📅 Task Calendar</Link></li>
              <li style={styles.item}><Link to="/admin/estimates" style={styles.link}>📄 Estimates</Link></li>
              <li style={styles.item}><Link to="/admin/invoices" style={styles.link}>🧾 Invoices</Link></li>
              <li style={styles.item}><Link to="/admin/payments" style={styles.link}>💳 Payments</Link></li>
              <li style={styles.item}><Link to="/admin/expenses" style={styles.link}>💰 Expenses</Link></li>

              {/* Notice */}
              <li style={styles.item}>
                <Link to="/admin/notices" style={styles.link}>📢 Notice</Link>
              </li>

              <li style={styles.item}><Link to="/admin/events" style={styles.link}>📅 Events</Link></li>
              <li style={styles.item}><Link to="/admin/timelogs" style={styles.link}>⏱ Time Logs</Link></li>
              <li style={styles.item}><Link to="/admin/tasks" style={styles.link}>📝 Tasks</Link></li>
              <li style={styles.item}><Link to="/admin/tickets" style={styles.link}>🎫 Tickets</Link></li>
              <li style={styles.item}><Link to="/admin/messages" style={styles.link}>💬 Messages</Link></li>

              {/* Reports */}
              <li style={styles.sectionTitle}>Reports</li>
              <li style={styles.item}><Link to="/admin/reports/tasks" style={styles.link}>📊 Task Report</Link></li>
              <li style={styles.item}><Link to="/admin/reports/timelog" style={styles.link}>⏱ Time Log Report</Link></li>
              <li style={styles.item}><Link to="/admin/reports/finance" style={styles.link}>💹 Finance Report</Link></li>
              <li style={styles.item}><Link to="/admin/reports/income-vs-expense" style={styles.link}>📈 Income vs Expense</Link></li>

              {/* Settings */}
              <li style={styles.sectionTitle}>Settings</li>
              <li style={styles.item}><Link to="/admin/settings/account" style={styles.link}>⚙ Account Settings</Link></li>
              <li style={styles.item}><Link to="/admin/settings/email" style={styles.link}>📧 Email Settings</Link></li>
              <li style={styles.item}><Link to="/admin/settings/modules" style={styles.link}>🧩 Module Settings</Link></li>
              <li style={styles.item}><Link to="/admin/settings/currency" style={styles.link}>💱 Currency Settings</Link></li>
              <li style={styles.item}><Link to="/admin/settings/theme" style={styles.link}>🎨 Theme Settings</Link></li>
              <li style={styles.item}><Link to="/admin/settings/tickets" style={styles.link}>🎫 Ticket Settings</Link></li>
              <li style={styles.item}><Link to="/admin/settings/attendance" style={styles.link}>📆 Attendance Settings</Link></li>
              <li style={styles.item}><Link to="/admin/settings/roles" style={styles.link}>🔐 Roles & Permissions</Link></li>
            </>
          )}

          {/* ---------------- EMPLOYEE MENU ---------------- */}
{role === "employee" && (
  <>
    <li style={styles.item}>
      <Link to="/employee/dashboard" style={styles.link}>🏠 Dashboard</Link>
    </li>

    <li style={styles.item}>
      <Link to="/employee/attendance" style={styles.link}>🕒 Attendance</Link>
    </li>

    <li style={styles.item}>
      <Link to="/employee/projects" style={styles.link}>📁 Projects</Link>
    </li>

    <li style={styles.item}>
      <Link to="/employee/tasks" style={styles.link}>📝 Tasks</Link>
    </li>

    <li style={styles.item}>
      <Link to="/employee/tickets" style={styles.link}>🎫 Tickets</Link>
    </li>

    <li style={styles.item}>
      <Link to="/employee/messages" style={styles.link}>💬 Messages</Link>
    </li>

    <li style={styles.item}>
      <Link to="/employee/stickynotes" style={styles.link}>📝 Sticky Notes</Link>
    </li>

    <li style={styles.item}>
      <Link to="/employee/notices" style={styles.link}>📢 Notices</Link>
    </li>
  </>
)}

          {/* ---------------- CLIENT MENU ---------------- */}
          {role === "client" && (
            <>
              <li style={styles.item}><Link to="/client/dashboard" style={styles.link}>🏠 Dashboard</Link></li>
              <li style={styles.item}><Link to="/client/projects" style={styles.link}>📁 Projects</Link></li>
              <li style={styles.item}><Link to="/client/invoices" style={styles.link}>🧾 Invoices</Link></li>
              <li style={styles.item}><Link to="/client/issues" style={styles.link}>❗ Issues</Link></li>
              <li style={styles.item}><Link to="/client/estimates" style={styles.link}>📄 Estimates</Link></li>
              <li style={styles.item}><Link to="/client/stickynotes" style={styles.link}>📝 Sticky Notes</Link></li>
            </>
          )}

        </ul>
      </nav>
    </aside>
  );
}

const styles = {
  sidebar: {
    width: "240px",
    background: "#1A1A1A",
    color: "white",
    minHeight: "100vh",
    paddingTop: "15px",
  },
  logoBox: {
    display: "flex",
    alignItems: "center",
    paddingLeft: "18px",
    marginBottom: "10px",
  },
  logo: {
    background: "#e74c3c",
    color: "white",
    width: "32px",
    height: "32px",
    borderRadius: "4px",
    display: "flex",
    alignItems: "center",
    justifyContent: "center",
    fontWeight: "bold",
    marginRight: "8px",
  },
  roleBox: {
    paddingLeft: "18px",
    paddingBottom: "10px",
    opacity: 0.7,
  },
  roleText: {
    fontSize: "12px",
    letterSpacing: "0.5px",
  },
  menu: {
    listStyle: "none",
    padding: 0,
    marginTop: "15px",
  },
  item: {
    padding: "10px 18px",
  },
  link: {
    color: "#eee",
    textDecoration: "none",
    fontSize: "14px",
  },
  sectionTitle: {
    padding: "10px 18px",
    color: "#999",
    fontSize: "12px",
    marginTop: "10px",
    textTransform: "uppercase",
  },
};
