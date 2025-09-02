<template>
  <div id="app">
    <NavBar />
    <main>
      <router-view />
    </main>
  </div>
</template>

<script>
import NavBar from './components/NavBar.vue';

export default {
  name: 'App',
  components: {
    NavBar
  }
};
</script>

<style scoped>

#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  background-color: #DDA17B;
  min-height: 100vh;
}

main {
  padding: 1rem;
}

.dark-mode {
  background-color: #1a1a1a;
  color: #f0f0f0;
}

.dark-mode section {
  background-color: #2a2a2a;
}

.dark-mode .card {
  background-color: #3a3a3a;
  color: #fff;
  border-color: #555;
}

.dark-mode header,
.dark-mode footer {
  background-color: #2a2a2a;
}

</style>
