import axios from '../utils/axiosInstance';
export const employeeService = {
  getMyProjects: () => axios.get('/api/employee/projects'),
  getMyTasks: () => axios.get('/api/employee/tasks'),
};
export default employeeService;
