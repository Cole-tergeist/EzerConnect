import axios from "axios";

const BASE_URL = "http://localhost:9000";

export default {
  getEvents() {
    return axios.get(`${BASE_URL}/events`);
  },
  getClasses() {
    return axios.get(`${BASE_URL}/events/classes`);
  }
};
