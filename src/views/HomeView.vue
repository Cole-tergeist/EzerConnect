<template>
  <main>
    <div class="home-grid">
      <section>
        <h2>Upcoming Appointments</h2>
        <div class="card-container">
          <Card v-for="appt in appointments" :key="appt.id" :card="appt" type="appointment" />
          <router-link to="/appointments/book" class="action-btn">Book Appointment</router-link>
        </div>
      </section>

      <section>
        <h2>Moms Near You</h2>
        <div class="card-container">
          <Card v-for="mom in moms" :key="mom.id" :card="mom" type="mom" />
        </div>
      </section>

      <section>
        <h2>Events Near You</h2>
        <div class="card-container">
          <Card v-for="event in events" :key="event.id" :card="event" type="event" />
        </div>
      </section>

      <section>
        <h2>Classes Available</h2>
        <div class="card-container">
          <Card v-for="classItem in classes" :key="classItem.id" :card="classItem" type="class" />
        </div>
      </section>
    </div>
  </main>

  <footer>
      <div id="news-ticker">{{ tickerMessages[currentTickerIndex] }}</div>
      <div id="copyright">© 2025 EzerConnect</div>
    </footer>
</template>



<script>
import Card from '../components/Card.vue';
import HomeService from '../services/HomeService';
import AppointmentService from '../services/AppointmentService';

export default {
  name: 'HomeView',
  components: { Card },
  data() {
    return {
      appointments: [],
      moms: [],
      events: [],
      classes: [],
      tickerMessages: [
        'Welcome To EzerConnet!',
        'Sarah & Jake are at Week 26!',
        'Emma & Zane just had their 20-week scan!',
        'Monica & Reyes are attending prenatal yoga!'
      ],
      currentTickerIndex: 0
    };
  },
  mounted() {
    this.fetchHomeData();
    setInterval(() => {
      this.currentTickerIndex =
        (this.currentTickerIndex + 1) % this.tickerMessages.length;
    }, 5000);
  },
  methods: {
  fetchHomeData() {
    const userId = this.$store.state.user?.id;
  AppointmentService.getAppointmentsByUserId(userId)
  .then(res => {
    this.notification = 'Appointment booked successfully!';
    this.appointments = res.data;
  })
  .catch(() => {
    this.$store.commit('SET_NOTIFICATION', 'Failed to load appointments.');
  });

  HomeService.getEvents()
    .then(res => (this.events = res.data))
    .catch(() =>
      this.$store.commit('SET_NOTIFICATION', 'Failed to load events.')
    );

  HomeService.getClasses()
    .then(res => {
      this.classes = res.data;
    })
    .catch(() =>
      this.$store.commit('SET_NOTIFICATION', 'Failed to load classes.')
    );
    
  HomeService.getMoms()
    .then(res => (this.moms = res.data))
    .catch(() =>
      this.$store.commit('SET_NOTIFICATION', 'Failed to load moms.')
    );
    }
  }
};
</script>

<style scoped>

</style>

