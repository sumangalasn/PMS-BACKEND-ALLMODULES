import axiosInstance from "../utils/axiosInstance";

const adminService = {

  getClients: () => axiosInstance.get("/api/admin/clients"),

  addClient: (data) => axiosInstance.post("/api/admin/clients", data),

  updateClient: (id, data) =>
    axiosInstance.put(`/api/admin/clients/${id}`, data),

  deleteClient: (id) =>
    axiosInstance.delete(`/api/admin/clients/${id}`),
  getEmployees: () => axiosInstance.get("/api/admin/employees"),

  getProjects: () => axiosInstance.get("/api/admin/projects"),

  getTasks: () => axiosInstance.get("/api/admin/tasks"),

};

export default adminService;
