import axios from 'axios';

const BASE_URL = 'http://localhost:9000';

export default {
  getInbox() {
    return axios.get(`/messages/inbox`);
  },
  sendMessage(message) {
    return axios.post(`/messages`, message);
  }
};
