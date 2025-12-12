import axios from 'axios';

const API_BASE_URL = 'http://localhost:8085/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Add token to requests if available
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Handle 401 and 403 responses
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      // Clear auth data and redirect to login
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      if (window.location.pathname !== '/login') {
        window.location.href = '/login';
      }
    } else if (error.response?.status === 403) {
      // Forbidden - user doesn't have permission
      console.error('Access denied: Insufficient permissions');
    }
    return Promise.reject(error);
  }
);

// Film API
export const filmAPI = {
  getAll: () => api.get('/films'),
  getById: (id) => api.get(`/films/${id}`),
  create: (film) => api.post('/films', film),
  update: (id, film) => api.put(`/films/${id}`, film),
  delete: (id) => api.delete(`/films/${id}`),
  getByCategory: (categoryId) => api.get(`/films/category/${categoryId}`),
  searchByTitle: (title) => api.get(`/films/search/title?title=${encodeURIComponent(title)}`),
  searchByDirector: (director) => api.get(`/films/search/director?director=${encodeURIComponent(director)}`),
  getByYearRange: (startYear, endYear) => 
    api.get(`/films/year-range?startYear=${startYear}&endYear=${endYear}`),
  getByMinRating: (minRating) => api.get(`/films/rating?minRating=${minRating}`),
};

// Category API
export const categoryAPI = {
  getAll: () => api.get('/categories'),
  getById: (id) => api.get(`/categories/${id}`),
  create: (category) => api.post('/categories', category),
  update: (id, category) => api.put(`/categories/${id}`, category),
  delete: (id) => api.delete(`/categories/${id}`),
};

// User API
export const userAPI = {
  getAll: () => api.get('/users'),
  getById: (id) => api.get(`/users/${id}`),
  create: (user) => api.post('/users', user),
  update: (id, user) => api.put(`/users/${id}`, user),
  delete: (id) => api.delete(`/users/${id}`),
};

// Auth API
export const authAPI = {
  login: (username, password) => api.post('/auth/login', { username, password }),
  register: (userData) => api.post('/auth/register', userData),
  forgotPassword: (email) => api.post('/auth/forgot-password', { email }),
  resetPassword: (token, newPassword) => api.post('/auth/reset-password', { token, newPassword }),
  validateResetToken: (token) => api.get(`/auth/validate-reset-token?token=${token}`),
};

export default api;


