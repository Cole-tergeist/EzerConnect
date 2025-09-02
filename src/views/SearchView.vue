<template>
  <main>
    <div class="search-container">
      <h2>Search Events & Classes</h2>

      <div class="search-controls">
        <select v-model="searchType" @change="loadResults">
          <option value="event">Events</option>
          <option value="class">Classes</option>
          <option value="user">Users</option>
        </select>
        <input v-model="searchTerm" placeholder="Search by title or location" />
      </div>

      <div class="results-grid">
        <Card
          v-for="item in filteredResults"
          :key="item.id"
          :card="item"
          :type="searchType"
        />
      </div>
    </div>
  </main>
</template>

<script>
import Card from "../components/Card.vue";
import SearchService from "../services/SearchService";
import ProfileService from "../services/ProfileService";

export default {
  name: "SearchView",
  components: { Card },
  data() {
    return {
      searchType: "event",
      user: [],
      searchTerm: "",
      results: []
    };
  },
  computed: {
    filteredResults() {
      const term = this.searchTerm.toLowerCase();
      return this.results.filter(item =>
        (item.title?.toLowerCase().includes(term) || item.location?.toLowerCase().includes(term))
      );
    }
  },
  methods: {
    async loadResults() {
      try {
        if (this.searchType === "event") {
          const response = await SearchService.getEvents();
          this.results = response.data;
        } else {
          const response = await SearchService.getClasses();
          this.results = response.data;
        } 
        if (this.searchType === "user") {
          const response = await ProfileService.getAllProfiles();
          this.results = response.data
        }
      } catch (err) {
        console.error("Failed to load search results:", err);
      }
    }
  },
  mounted() {
    this.loadResults();
  }
};
</script>

<style scoped>
.search-container {
  padding: 2rem;
  text-align: center;
}

.search-controls {
  display: flex;
  justify-content: center;
  gap: 1rem;
  margin-bottom: 1.5rem;
}

.results-grid {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 1rem;
}
</style>
