<template>
  <div class="card">
    <template v-if="type === 'appointment'">
      <p><strong>{{ formatDate(card.appointmentTime) }}</strong></p>
      <p>{{ card.firstName }} {{ card.lastName }}</p>
      <p>Status: {{ card.status }}</p>
    </template>

    <template v-else-if="type === 'mom' || type === 'user'">
      <p><strong>{{ card.firstName || 'First' }} {{ card.lastName || 'Last' }}</strong></p>
      <p><strong>Location:</strong> {{ card.location || 'Unknown' }}</p>
      <p><strong>Bio:</strong> {{ card.bio || 'No bio' }}</p>
      <p><strong>Preferences:</strong> {{ card.birthPreferences || 'None listed' }}</p>
    </template>

    <template v-else-if="type === 'event'">
      <p><strong>{{ card.title }}</strong></p>
      <p>{{ card.location }}</p>
      <p>{{ formatDate(card.eventDate) }}</p>
      <button v-if="!card.accepted" class="action-btn" @click="acceptClass(card)">RSVP</button>
      <p v-else class="accepted-text"> Accepted: See You There!</p>
    </template>

    <template v-else-if="type === 'class'">
      <p><strong>{{ card.title }}</strong></p>
      <p>{{ card.location }}</p>
      <p>{{ formatDate(card.eventDate) }}</p>
        <button v-if="!card.accepted" class="action-btn"@click="acceptClass(card)">RSVP</button>
      <p v-else class="accepted-text"> Accepted: See You There!</p>
    </template>

  </div>
</template>

<script>
import RsvpService from '../services/RsvpService';

export default {
  name: 'Card',
  props: {
    card: {
      type: Object,
      required: true
    },
    type: {
      type: String,
      required: true
    }
  },
  methods: {
    formatDate(date) {
      return new Date(date).toLocaleString('en-US', {
        month: 'long',
        day: 'numeric',
        year: 'numeric',
        hour: '2-digit',
        minute: '2-digit',
        hour12: true
      });
    },
    acceptClass(card) {
    const userId = this.$store.state.user.id;

    RsvpService.sendRsvp(userId, card.id)
      .then(() => {
        card.accepted = true;
        this.$store.commit('SET_NOTIFICATION', {
          type: 'success'
        });
      })
      .catch(() => {
        this.$store.commit('SET_NOTIFICATION', {
          message: 'Could not RSVP. Try again.',
          type: 'error'
        });
      });
    }
  }
};
</script>


<style scoped>

</style>
