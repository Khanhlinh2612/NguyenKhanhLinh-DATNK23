
import axios from 'axios';

const api = axios.create({
  baseURL: import.meta.env.VITE_API_URL || 'http://localhost:8080/api',
  headers: {
    'Content-Type': 'application/json',
  },
  timeout: 10000,
});

// Tự động đính kèm JWT vào request.
api.interceptors.request.use((config) => {
  const isAuthRequest =
    config.url?.includes('/auth/login') ||
    config.url?.includes('/auth/register');

  const token = localStorage.getItem('klinh-token');

  if (token && !isAuthRequest) {
    config.headers.Authorization = `Bearer ${token}`;
  }

  return config;
});

// Xử lý khi phiên đăng nhập hết hạn.
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('klinh-token');
      localStorage.removeItem('klinh-user');
    }

    return Promise.reject(error);
  }
);

export default api;

