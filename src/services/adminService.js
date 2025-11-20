import axiosInstance from "../utils/axiosInstance";

const adminService = {
  /** Clients */
  getClients: () => axiosInstance.get("/api/admin/clients"),
  addClient: (data) => axiosInstance.post("/api/admin/clients", data),
  updateClient: (id, data) =>
    axiosInstance.put(`/api/admin/clients/${id}`, data),
  deleteClient: (id) => axiosInstance.delete(`/api/admin/clients/${id}`),

  /** Employees */
  getEmployees: () => axiosInstance.get("/api/admin/employees"),
  addEmployee: (data) => axiosInstance.post("/api/admin/employees", data),
  updateEmployee: (id, data) =>
    axiosInstance.put(`/api/admin/employees/${id}`, data),
  deleteEmployee: (id) => axiosInstance.delete(`/api/admin/employees/${id}`),

  /** Projects */
  getProjects: () => axiosInstance.get("/api/admin/projects"),
  addProject: (data) => axiosInstance.post("/api/admin/projects", data),
  updateProject: (id, data) =>
    axiosInstance.put(`/api/admin/projects/${id}`, data),
  deleteProject: (id) => axiosInstance.delete(`/api/admin/projects/${id}`),

  /** Tasks */
  getTasks: () => axiosInstance.get("/api/admin/tasks"),
  addTask: (data) => axiosInstance.post("/api/admin/tasks", data),
  updateTask: (id, data) =>
    axiosInstance.put(`/api/admin/tasks/${id}`, data),
  deleteTask: (id) => axiosInstance.delete(`/api/admin/tasks/${id}`),

  getTasksByDateRange: (start, end) =>
    axiosInstance.get("/api/admin/tasks/date-range", {
      params: { start, end },
    }),
  /** Tickets */
  getTickets: ({ page, size, search, startDate, endDate }) =>
    axiosInstance.get("/api/admin/tickets", {
      params: { page, size, search, startDate, endDate },
    }),

  getTicketById: (id) =>
    axiosInstance.get(`/api/admin/tickets/${id}`),

  addTicket: (data) =>
    axiosInstance.post("/api/admin/tickets", data),

  updateTicket: (id, data) =>
    axiosInstance.put(`/api/admin/tickets/${id}`, data),

  deleteTicket: (id) =>
    axiosInstance.delete(`/api/admin/tickets/${id}`),

  getTicketsByDateRange: (startDate, endDate) =>
    axiosInstance.get("/api/admin/tickets/date-range", {
      params: { startDate, endDate },
    }),

  /** Invoices */
  getInvoices: () => axiosInstance.get("/api/admin/invoices"),
  addInvoice: (data) => axiosInstance.post("/api/admin/invoices", data),
  updateInvoice: (id, data) =>
    axiosInstance.put(`/api/admin/invoices/${id}`, data),
  deleteInvoice: (id) => axiosInstance.delete(`/api/admin/invoices/${id}`),

  /** Estimates */
  getEstimates: () => axiosInstance.get("/api/admin/estimates"),
  addEstimate: (data) => axiosInstance.post("/api/admin/estimates", data),
  updateEstimate: (id, data) =>
    axiosInstance.put(`/api/admin/estimates/${id}`, data),
  deleteEstimate: (id) => axiosInstance.delete(`/api/admin/estimates/${id}`),

  /** Payments */
  getPayments: () => axiosInstance.get("/api/admin/payments"),
  addPayment: (data) => axiosInstance.post("/api/admin/payments", data),
  updatePayment: (id, data) =>
    axiosInstance.put(`/api/admin/payments/${id}`, data),
  deletePayment: (id) => axiosInstance.delete(`/api/admin/payments/${id}`),

  /** Expenses */
  getExpenses: () => axiosInstance.get("/api/admin/expenses"),
  addExpense: (data) => axiosInstance.post("/api/admin/expenses", data),
  updateExpense: (id, data) =>
    axiosInstance.put(`/api/admin/expenses/${id}`, data),
  deleteExpense: (id) => axiosInstance.delete(`/api/admin/expenses/${id}`),

  /** Tickets */
  getTickets: () => axiosInstance.get("/api/admin/tickets"),
  addTicket: (data) => axiosInstance.post("/api/admin/tickets", data),
/** Notices */
getNotices: () => axiosInstance.get("/api/admin/notices"),

getNoticeById: (id) =>
  axiosInstance.get(`/api/admin/notices/${id}`),

addNotice: (data) =>
  axiosInstance.post("/api/admin/notices", data),

updateNotice: (id, data) =>
  axiosInstance.put(`/api/admin/notices/${id}`, data),

deleteNotice: (id) =>
  axiosInstance.delete(`/api/admin/notices/${id}`),


  /** Email Settings */
  getEmailSettings: () => axiosInstance.get("/api/admin/email-settings"),
  updateEmailSettings: (data) =>
    axiosInstance.put("/api/admin/email-settings", data),

  /** Currencies */
  getCurrencies: () => axiosInstance.get("/api/admin/currencies"),
  addCurrency: (data) => axiosInstance.post("/api/admin/currencies", data),

  /** Theme */
  getThemeSettings: () => axiosInstance.get("/api/admin/theme-settings"),

  /** Time Logs */
  getTimeLogs: () => axiosInstance.get("/api/admin/time-logs"),
  getTimeLogReport: () => axiosInstance.get("/api/admin/time-log-report"),

  /** Events */
  getEvents: () => axiosInstance.get("/api/admin/events"),
  addEvent: (data) => axiosInstance.post("/api/admin/events", data),

  /** Finance Report */
  getFinanceReport: () => axiosInstance.get("/api/admin/finance"),
  getIncomeVsExpenseReport: () =>
    axiosInstance.get("/api/admin/income-expense-report"),

  /** Role Permissions */
  getRolePermissions: () => axiosInstance.get("/api/admin/role-permissions"),

  /** Attendance */
  getAttendanceSettings: () =>
    axiosInstance.get("/api/admin/attendance-settings"),

  getAttendance: ({ start, end, employeeId }) =>
    axiosInstance.get("/api/admin/attendance", {
      params: { start, end, employeeId },
    }),

  markAttendance: (data) =>
    axiosInstance.post("/api/admin/attendance/mark", data),

  clockIn: (data) =>
    axiosInstance.post("/api/admin/attendance/clock-in", data),

  clockOut: (data) =>
    axiosInstance.post("/api/admin/attendance/clock-out", data),
};

export default adminService;
