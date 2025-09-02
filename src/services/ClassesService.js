import axios from 'axios';

const http = axios.create({
  baseURL: 'http://localhost:9000'
});

export default {
  getAllClasses() {
    return http.get('/events/type/class');
  },
  rsvpToClass(classId, userId) {
    return http.post(`/events/${classId}/rsvp`, { userId });
  }
}
