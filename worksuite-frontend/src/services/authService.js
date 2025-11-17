import axios from '../utils/axiosInstance';

const authService = {
  login: (payload) => {
    return axios.post('/api/auth/login', payload);
  },

  signup: (payload) => {
    return axios.post('/api/auth/signup', payload);
  }
};

export default authService;
