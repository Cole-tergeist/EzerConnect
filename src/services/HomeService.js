import axios from 'axios';

const http = axios.create({
  baseURL: 'http://localhost:9000'
});


http.interceptors.request.use(config => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  });


export default {
  getAppointments() {
    return http.get('/appointments/all');
  },
  getEvents() {
    return http.get(`/events`);
  },
  getClasses() {
    return http.get(`/events/classes`);
  },
  getMoms() {
    return http.get('/profiles/users/pregnant');
  },
  putUser(id, updatedProfile) {
    return http.put('/profile/', updatedProfile);
  }
  
};