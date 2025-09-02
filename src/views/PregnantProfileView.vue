<template>
    <div class="pregnant-profile">
      <h2>{{ profile.name }}</h2>
      <p><strong>Location:</strong> {{ profile.location || 'Unknown' }}</p>
      <p><strong>Bio:</strong> {{ profile.bio || 'No bio available.' }}</p>
  
      <router-link to="/search">
        <button>Back to Search</button>
      </router-link>
    </div>
  </template>
  
  <script>
  import ProfileService from '../services/ProfileService';
  
  export default {
    name: 'PregnantProfileView',
    data() {
      return {
        profile: {},
        error: null,
      };
    },
    mounted() {
      const userId = this.$route.params.id;
  
      ProfileService.getProfileByUserId(userId)
        .then((res) => {
          this.profile = res.data;
        })
        .catch((err) => {
          this.error = 'Could not load profile.';
          console.error('Profile load error:', err);
        });
    }
  };
  </script>
  
  <style scoped>
  .pregnant-profile {
    max-width: 600px;
    margin: 0 auto;
    padding: 2rem;
  }
  </style>
  