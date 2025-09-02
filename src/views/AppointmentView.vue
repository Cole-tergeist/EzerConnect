<template>
  <div class="appointment-view">
    <h2>Upcoming Appointments</h2>

    <div v-if="appointments.length === 0">
      <p>No appointments found.</p>
    </div>

    <div v-else class="card-container">
      <Card
        v-for="appointment in appointments"
        :key="appointment.appointmentId"
        :appointment="appointment"
      />
    </div>

    <div class="make-appointment">
      <h3>Make Appointment</h3>
      <router-link to="/appointments/make">
        <button>Find Openings</button>
      </router-link>
    </div>
  </div>
</template>

<script>
import Card from "../components/Card.vue";
import AppointmentService from "../services/AppointmentService";
import store from "../store";

export default {
  name: "AppointmentView",
  components: {
    Card,
  },
  data() {
    return {
      appointments: [],
    };
  },
  computed: {
    userId() {
      return store.state.user?.id;
    },
  },
  mounted() {
    if (!this.userId) return;
    AppointmentService.getAppointments()
      .then((response) => {
        this.appointments = response.data;
        console.log("Fetched appointments:", this.appointments);
      })
      .catch((error) => {
        console.error("Failed to load appointments:", error);
      });
  },
};
</script>
  
  <style scoped>
  .appointments-view {
    padding: 2rem;
    max-width: 900px;
    margin: auto;
  }
  
  .card-container {
    display: flex;
    flex-wrap: wrap;
    gap: 1rem;
    margin-bottom: 2rem;
  }
  
  .new-appt {
    text-align: center;
  }
  
  .find-openings {
    padding: 0.75rem 1.5rem;
    font-size: 1rem;
    border: none;
    background-color: #4B5C4A;
    color: white;
    border-radius: 6px;
    cursor: pointer;
  }
  
  .find-openings:hover {
    background-color: #3b4939;
  }
  </style>