<template>
  <div class="edit-profile-card">
    <h2>Edit Profile</h2>
    <form @submit.prevent="save">
      <label>
        Location:
        <input v-model="profile.location" type="text" />
      </label>
      <label>
        Bio:
        <textarea v-model="profile.bio" rows="3"></textarea>
      </label>
      <label>
        Birth Preferences:
        <textarea v-model="profile.birthPreferences" rows="2"></textarea>
      </label>
      <button class="save-btn" type="submit">Save Changes</button>
    </form>
  </div>
</template>

<script>
import ProfileService from "../services/ProfileService";

export default {
  name: "EditProfileView",
  data() {
    return {
      profile: {
        location: "",
        bio: "",
        birthPreferences: ""
      }
    };
  },
  mounted() {
    const userId = this.$store.state.user.id;
    ProfileService.getProfileById(userId).then(res => {
      this.profile = res.data;
    });
  },
  methods: {
    save() {
      ProfileService.updateProfile(this.profile)
        .then(() => {
          this.$router.push("/profile");
        })
        .catch(() => {
          this.$store.commit("SET_NOTIFICATION", "Profile update failed.");
        });
    }
  }
};
</script>

<style scoped>
.edit-profile-card {
  background-color: #f0f0e8;
  padding: 2rem;
  max-width: 500px;
  margin: 2rem auto;
  border-radius: 12px;
  box-shadow: 0 0 12px #ccc;
}
label {
  display: block;
  margin: 1rem 0;
  font-weight: bold;
}
input,
textarea {
  width: 100%;
  padding: 0.5rem;
  margin-top: 0.25rem;
  border-radius: 6px;
  border: 1px solid #ccc;
}
.save-btn {
  background-color: #4a5f32;
  color: white;
  padding: 0.5rem 1rem;
  margin-top: 1rem;
  border: none;
  border-radius: 6px;
}
</style>
