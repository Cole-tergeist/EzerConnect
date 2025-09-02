import axios from 'axios';

export default {
  sendRsvp(userId, eventId) {
    return axios.post('/rsvps', {
      userId: userId,
      eventId: eventId
    });
  },

  getUserRsvps(userId) {
    return axios.get(`/rsvps/user/${userId}`);
  },

  getAllRsvps() {
    return axios.get('/rsvps/all');
  },

  updateRsvp(rsvpId, updatedData) {
    return axios.put(`/rsvps/${rsvpId}`, updatedData);
  },

  deleteRsvp(rsvpId) {
    return axios.delete(`/rsvps/${rsvpId}`);
  }
};
