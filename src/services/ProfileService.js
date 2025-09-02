import axios from 'axios';

const http = axios.create({
  baseURL: 'http://localhost:9000',
});

http.interceptors.request.use(config => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

function getCurrentUserProfile(userId) {
  return http.get(`/profiles/${userId}`);
}

function getProfileById(userId) {
  return http.get(`/profiles/${userId}`);
}

function updateProfile(profile) {
  return http.put('/profiles', profile);
}

function saveProfile(profile) {
  return http.post('/profiles', profile);
}

function getPregnantProfiles() {
  return http.get('/profiles/users/pregnant');
}

function getAllProfiles() {
  return http.get('/profiles');
}


export default {
  getCurrentUserProfile,
  getProfileById,
  updateProfile,
  saveProfile,
  getPregnantProfiles,
  getAllProfiles
};
