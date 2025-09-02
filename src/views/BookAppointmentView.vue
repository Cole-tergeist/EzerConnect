<template>
  <div class="book-appointment">
    <h2>Book an Appointment</h2>

    <div v-if="loading">Loading providers...</div>
    <div v-else>
      <form @submit.prevent="submitAppointment">
        <label for="provider-select">Select Provider:</label>
          <select
            id="provider-select"
            v-model.number="appointment.providerId"
            required
          >
            <option disabled value="">-- Choose a Provider --</option>
            <option
              v-for="pro in providers"
              :key="pro.profileId"
              :value="pro.userId"
            >
            {{ pro.firstName }} {{ pro.lastName }} – {{ pro.specialties }} ({{ pro.location || 'Unknown' }})
            </option>
          </select>


        <label for="appointment-time">Select Date and Time:</label>
        <input
          id="appointment-time"
          type="datetime-local"
          v-model="appointment.appointmentTime"
          required
        />

        <button type="submit">Book Appointment</button>
      </form>

      <p v-if="justBooked" class="success">Appointment booked successfully!</p>
    </div>
  </div>
</template>

<script>
import ProfileService from '../services/ProfileService';
import AppointmentService from '../services/AppointmentService';

export default {
  name: 'BookAppointmentView',
  data() {
    return {
      providers: [],
      loading: true,
      justBooked: false,
      appointment: {
        professionalId: '',
        appointmentTime: '',
        pregnantUserId: null,
        status: ''
      },
    };
  },
  mounted() {
    ProfileService.getAllProfiles().then((res) => {
      this.providers.splice(0, this.providers.length, ...res.data.filter(p =>
        p.specialties && p.specialties.trim() !== ''
      ));this.loading = false;
    }).catch((err) => {
      console.error('Failed to load providers:', err);
      this.loading = false;
    });
  },
  methods: {
    async submitAppointment() {
      try {
        this.appointment.pregnantUserId = this.$store.state.user.id;
        this.appointment.status = 'pending';

        const payload = {
          professionalId: this.appointment.providerId,
          appointmentTime: this.appointment.appointmentTime,
          pregnantUserId: this.$store.state.user.id,
          status: 'pending'
        };

        console.log('payload:', payload);
        await AppointmentService.addAppointment(payload);

        this.$router.push({ name: 'home' });
      } catch (err) {
        console.error('Booking failed', err);
        alert('Failed to book appointment. Please try again.');
      }
    }
  }
};
</script>

<style scoped>
.book-appointment {
  max-width: 500px;
  margin: auto;
  padding: 2rem;
}
form {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}
select, input {
  padding: 0.5rem;
  border-radius: 6px;
  border: 1px solid #ccc;
}
button {
  background-color: #3c7;
  color: white;
  padding: 0.75rem;
  border: none;
  border-radius: 6px;
  cursor: pointer;
}
.success {
  margin-top: 1rem;
  color: green;
}
</style>
