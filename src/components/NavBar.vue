<template>
  <nav class="nav">
    <div class="logo-container">
      <img src="../img/ec_logo.jpeg" alt="Default Profile" class="profile-img" />
      <router-link to="/" class="logo">EzerConnect</router-link>
    </div>
     <button class="menu-toggle" @click="toggleMenu">☰</button>
    <ul v-show="menuOpen || isDesktop" class="nav-links">
      <li>
        <router-link to="/">Home</router-link>
      </li>
      <li v-if="$store.state.user">
        <router-link to="/search" >Search</router-link>
      </li>
      <li v-if="$store.state.user">
        <router-link to="/profile">Profile</router-link>
      </li>
      <li v-if="$store.state.user">
        <router-link to="/messages" class="nav-link">Messages</router-link>
      </li>
      <li v-if="$store.state.user">
        <router-link to="/appointments/book">Book Appointment</router-link>
      </li>
      <li v-if="$store.state.user && $store.state.user.role === 'admin'">
        <router-link to="/admin">Admin Panel</router-link>
      </li>
      <li v-if="$store.state.user">
        <router-link to="/logout">Logout</router-link>
      </li>
      <li v-else>
        <router-link to="/login">Login</router-link>
      </li>
    </ul>
  </nav>
</template>

<script>
export default {
  name: 'NavBar',
  data() {
    return {
      menuOpen: false,
      isDesktop: window.innerWidth > 768
    };
  },
  methods: {
    toggleMenu() {
      this.menuOpen = !this.menuOpen;
    },
    updateWindowWidth() {
      this.isDesktop = window.innerWidth > 768;
    }
  },
  mounted() {
    window.addEventListener('resize', this.updateWindowWidth);
  },
  beforeUnmount() {
    window.removeEventListener('resize', this.updateWindowWidth);
  }
};
</script>

<style scoped>
.nav {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background-color: #4B5C4A;
  padding: 1rem;
  color: white;
}

.logo {
  font-weight: bold;
  font-size: 1.2rem;
  color: white;
  text-decoration: none;
}

.menu-toggle {
  display: none;
  background: none;
  color: white;
  font-size: 1.5rem;
  border: none;
}

.nav-links {
  list-style: none;
  display: flex;
  gap: 1rem;
  padding: 0;
}

.nav-links li a {
  color: white;
  text-decoration: none;
  padding: 0.25rem 0.5rem;
}

@media (max-width: 768px) {
  .menu-toggle {
    display: block;
  }

  .nav-links {
    flex-direction: column;
    background-color: #4B5C4A;
    position: absolute;
    top: 60px;
    left: 0;
    width: 100%;
    padding: 1rem;
  }
}

.logo-container {
  display: flex;
  align-items: center;
}
.profile-img {
  width: 50px;
  height: 50px;
  margin-right: 0.5rem;
  display: inline-block;
  vertical-align: middle;
  box-shadow: 0 2px 4px rgba(0,0,0,0.15);
  border-radius: 30%;
}
</style>
