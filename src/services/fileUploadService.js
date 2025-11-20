import axios from '../utils/axiosInstance';
export const uploadFile = (formData) => axios.post('/api/upload', formData, { headers: {'Content-Type':'multipart/form-data'} });
export default { uploadFile };
