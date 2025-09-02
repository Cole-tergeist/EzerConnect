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
      return http.get('/appointments');
  },      
  addAppointment(appt) {
    return http.post('/appointments', appt);
  },
  getAppointmentsByUserId(userId) {
    return http.get(`/appointments/user/${userId}`);
  }
};
