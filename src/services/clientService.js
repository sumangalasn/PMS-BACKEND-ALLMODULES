import axiosInstance from "../utils/axiosInstance";

const clientService = {

  // ----------------------------------------------------
  // ✅ CLIENT DASHBOARD
  // ----------------------------------------------------
  getDashboard: () => axiosInstance.get("/api/client/dashboard"),

  // ----------------------------------------------------
  // ✅ CLIENT PROJECTS
  // ----------------------------------------------------
  getProjects: () => axiosInstance.get("/api/client/projects"),

  // ----------------------------------------------------
  // ✅ CLIENT INVOICES
  // ----------------------------------------------------
  getInvoices: () => axiosInstance.get("/api/client/invoices"),

  // ----------------------------------------------------
  // ✅ CLIENT TICKETS
  // ----------------------------------------------------
  getTickets: () => axiosInstance.get("/api/client/tickets"),
  addTicket: (data) => axiosInstance.post("/api/client/tickets", data),

  // ----------------------------------------------------
  // ✅ CLIENT ESTIMATES
  // ----------------------------------------------------
  getEstimates: () => axiosInstance.get("/api/client/estimates"),

  // ----------------------------------------------------
  // ✅ CLIENT ISSUES
  // ----------------------------------------------------
  getIssues: () => axiosInstance.get("/api/client/issues"),

  // ----------------------------------------------------
  // ✅ CLIENT STICKY NOTES
  // ----------------------------------------------------
  getStickyNotes: () => axiosInstance.get("/api/client/stickynotes"),
  addStickyNote: (data) => axiosInstance.post("/api/client/stickynotes", data),
  deleteStickyNote: (id) =>
    axiosInstance.delete(`/api/client/stickynotes/${id}`),
};

export default clientService;
