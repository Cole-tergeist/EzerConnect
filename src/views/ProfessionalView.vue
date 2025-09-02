<template>
    <div class="professional-view">
      <h1>Professional Profile</h1>
  
      <div v-if="professional" class="profile-card">
        <h2>{{ professional.name }}</h2>
        <p><strong>Location:</strong> {{ professional.location }}</p>
        <p><strong>Specialties:</strong> {{ professional.specialties }}</p>
        <p><strong>Experience:</strong> {{ professional.experience }}</p>
        <p><strong>Bio:</strong> {{ professional.bio }}</p>
        <p><strong>Birth Preferences:</strong> {{ professional.birthPreferences }}</p>
      </div>
  
      <div v-else>
        <p>Loading profile...</p>
      </div>
    </div>
  </template>
  
  <script>
  import HomeService from '../services/HomeService';
  
  export default {
    name: 'ProfessionalView',
    data() {
      return {
        professional: null
      };
    },
    mounted() {
      const id = this.$route.params.id;
      HomeService.getMoms().then(res => {
        this.professional = res.data.find(p => p.id == id);
      }).catch(() => {
        this.$store.commit('SET_NOTIFICATION', 'Failed to load profile.');
      });
    }
  };
  </script>
  
  <style scoped>
  .professional-view {
    max-width: 800px;
    margin: 0 auto;
    padding: 2rem;
  }
  
  .profile-card {
    border: 1px solid #ccc;
    border-radius: 8px;
    padding: 1.5rem;
    background-color: #fff;
  }
  </style>