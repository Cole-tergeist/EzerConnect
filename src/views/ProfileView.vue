<template>
  <div class="profile-page">
    <div class="profile-card">
      <img src="../img/ec_logo.jpeg" alt="Default Profile" class="profile-img" />
      <div class="profile-header">Your Profile</div>
      <div class="profile-row"><span class="profile-label">Name:</span><span class="profile-value">{{ $store.state.user.name }}</span></div>
      <div class="profile-row"><span class="profile-label">Username:</span><span class="profile-value">{{ $store.state.user.username }}</span></div>
      <div class="profile-row"><span class="profile-label">Location:</span><span class="profile-value">{{ profile.location }}</span></div>
      <div class="profile-row"><span class="profile-label">Bio:</span><span class="profile-value">{{ profile.bio }}</span></div>
      <div class="profile-row"><span class="profile-label">Birth Preferences:</span><span class="profile-value">{{ profile.birthPreferences }}</span></div>
      
      <button class="edit-button" @click="goToEdit">Edit Profile</button>
    </div>
  </div>
</template>

<script>
import ProfileService from "../services/ProfileService";

export default {
  name: "ProfileView",
  data() {
    return {
      profile: {},
      loading: true,
    };
  },
  mounted() {
  const currentId = this.$store.state.user.id;
  ProfileService.getProfileById(currentId)
    .then(res => {
      const raw = res.data;
      console.log("Raw profile payload:", raw);

      Object.assign(this.profile, {
        username: raw.username,
        location: raw.location,
        bio: raw.bio,
        birthPreferences: raw.birth_preferences
      });
    })
    .catch(() => {
      this.$store.commit('SET_NOTIFICATION', 'Failed to load profile.');
    });
},
  methods: {
    goToEdit() {
      this.$router.push("/profile/edit");
    }
  }
};
</script>

<style scoped>
.profile-page {
  padding: 2rem;
  min-height: 100vh;
}

.profile-card {
  background-color: #e6ecdc;
  color: #1e1e1e;
  max-width: 600px;
  margin: 0 auto;
  padding: 2rem;
  border-radius: 12px;
  box-shadow: 0 4px 8px rgba(0,0,0,0.1);
  text-align: left;
}

.profile-header {
  text-align: center;
  font-size: 1.8rem;
  font-weight: bold;
  margin-bottom: 2rem;
  color: #2e2e2e;
}

.profile-row {
  margin-bottom: 1rem;
}

.profile-label {
  font-weight: bold;
  margin-bottom: 0.3rem;
  display: block;
}

.profile-value {
  margin-left: 0.5rem;
}

.edit-button {
  background-color: #4a5b44;
  color: #fff;
  font-weight: bold;
  border: none;
  padding: 0.6rem 1.2rem;
  border-radius: 8px;
  cursor: pointer;
  margin-top: 1rem;
  display: block;
  width: fit-content;
  transition: background 0.3s ease;
}

.edit-button:hover {
  background-color: #3b4836;
}
.profile-page {
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 2rem;
}

.profile-card {
  background-color: #edf0e3;
  border-radius: 10px;
  box-shadow: 0 4px 8px rgba(0,0,0,0.15);
  padding: 2rem;
  width: 90%;
  max-width: 500px;
  text-align: center;
}

.profile-header {
  font-size: 1.5rem;
  font-weight: bold;
  margin-bottom: 1.25rem;
}

.profile-img {
  width: 110px;
  height: 110px;
  object-fit: cover;
  border-radius: 50%;
  margin: 0 auto 1.5rem;
  display: block;
  border: 2px solid #fff;
  box-shadow: 0 2px 4px rgba(0,0,0,0.15);
}

.profile-row {
  display: flex;
  justify-content: space-between;
  margin: 0.4rem 0;
  text-align: left;
}

.profile-label {
  font-weight: bold;
  color: #2c2c2c;
}

.profile-value {
  color: #333;
  margin-left: 0.5rem;
  flex: 1;
  text-align: right;
}

.edit-button {
  margin-top: 1.5rem;
  background-color: #4c5b3b;
  color: white;
  border: none;
  padding: 0.6rem 1.2rem;
  border-radius: 6px;
  cursor: pointer;
  transition: 0.2s ease;
}

.edit-button:hover {
  background-color: #3a452d;
}

</style>
