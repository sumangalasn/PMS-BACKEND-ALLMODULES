import axios from '../utils/axiosInstance';
export const clientService = {
  getProjects: () => axios.get('/api/client/projects'),
  getInvoices: () => axios.get('/api/client/invoices'),
};
export default clientService;
