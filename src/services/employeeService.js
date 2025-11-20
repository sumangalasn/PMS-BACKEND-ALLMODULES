import axiosInstance from "../utils/axiosInstance";

const employeeService = {

  /* ==============================
      DASHBOARD
  ============================== */
  getDashboard: () => axiosInstance.get("/api/employee/employeedashboard"),

  /* ==============================
      ATTENDANCE
  ============================== */
  getAttendance: () => axiosInstance.get("/api/employee/attendance"),
  getAttendanceByDateRange: (start, end) =>
    axiosInstance.get(`/api/employee/attendance?start=${start}&end=${end}`),

  markAttendance: (data) =>
    axiosInstance.post("/api/employee/attendance", data),

  clockIn: () => axiosInstance.post("/api/employee/attendance/clock-in"),
  clockOut: () => axiosInstance.post("/api/employee/attendance/clock-out"),

  /* ==============================
      PROJECTS
  ============================== */
  getProjects: () => axiosInstance.get("/api/employee/projects"),
  getProjectById: (id) =>
    axiosInstance.get(`/api/employee/projects/${id}`),

  /* ==============================
      TASKS
  ============================== */
  getTasks: () => axiosInstance.get("/api/employee/tasks"),
  getTaskById: (id) => axiosInstance.get(`/api/employee/tasks/${id}`),
  updateTaskStatus: (id, data) =>
    axiosInstance.put(`/api/employee/tasks/${id}/status`, data),

  /* ==============================
      TICKETS
  ============================== */
  getTickets: () => axiosInstance.get("/api/employee/tickets"),
  getTicketById: (id) => axiosInstance.get(`/api/employee/tickets/${id}`),
  addTicket: (data) => axiosInstance.post("/api/employee/tickets", data),
  replyTicket: (id, data) =>
    axiosInstance.post(`/api/employee/tickets/${id}/reply`, data),

  /* ==============================
      EXPENSES
  ============================== */
  getExpenses: () => axiosInstance.get("/api/employee/expenses"),
  getExpenseById: (id) =>
    axiosInstance.get(`/api/employee/expenses/${id}`),
  addExpense: (data) =>
    axiosInstance.post("/api/employee/expenses", data),

  /* ==============================
      MESSAGES / CHAT
  ============================== */
  getMessages: () => axiosInstance.get("/api/employee/messages"),
  getChatUsers: () => axiosInstance.get("/api/employee/chat/users"),
  getChatThread: (userId) =>
    axiosInstance.get(`/api/employee/messages/${userId}`),
  sendMessage: (data) =>
    axiosInstance.post("/api/employee/messages", data),

  /* ==============================
      STICKY NOTES
  ============================== */
  getStickyNotes: () => axiosInstance.get("/api/employee/stickynotes"),
  addStickyNote: (data) =>
    axiosInstance.post("/api/employee/stickynotes", data),
  deleteStickyNote: (id) =>
    axiosInstance.delete(`/api/employee/stickynotes/${id}`),

  /* ==============================
      NOTICES
  ============================== */
  getNotices: () => axiosInstance.get("/api/employee/notices"),
  getNoticeById: (id) =>
    axiosInstance.get(`/api/employee/notices/${id}`),

  /* ==============================
      PROFILE
  ============================== */
  getProfile: () => axiosInstance.get("/api/employee/profile"),
  updateProfile: (data) =>
    axiosInstance.put("/api/employee/profile", data),

  changePassword: (data) =>
    axiosInstance.put("/api/employee/profile/change-password", data),

  uploadProfileImage: (data) =>
    axiosInstance.post("/api/employee/profile/upload", data),

  /* ==============================
      DOCUMENTS
  ============================== */
  getDocuments: () => axiosInstance.get("/api/employee/documents"),
  uploadDocument: (data) =>
    axiosInstance.post("/api/employee/documents", data),
  deleteDocument: (id) =>
    axiosInstance.delete(`/api/employee/documents/${id}`),

  /* ==============================
      PAYROLL
  ============================== */
  getPayslips: () => axiosInstance.get("/api/employee/payroll"),
  getPayslipById: (id) =>
    axiosInstance.get(`/api/employee/payroll/${id}`),

  /* ==============================
      LEAVES
  ============================== */
  getLeaves: () => axiosInstance.get("/api/employee/leaves"),
  applyLeave: (data) =>
    axiosInstance.post("/api/employee/leaves", data),
  cancelLeave: (id) =>
    axiosInstance.delete(`/api/employee/leaves/${id}`),

  /* ==============================
      TIME LOGS
  ============================== */
  getTimeLogs: () => axiosInstance.get("/api/employee/timelogs"),
  addTimeLog: (data) =>
    axiosInstance.post("/api/employee/timelogs", data),
  deleteTimeLog: (id) =>
    axiosInstance.delete(`/api/employee/timelogs/${id}`),

  /* ==============================
      HOLIDAYS
  ============================== */
  getHolidays: () => axiosInstance.get("/api/employee/holidays"),
};

export default employeeService;
