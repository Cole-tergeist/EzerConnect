<template>
  <div class="messages-view">
    <h2>Send a Message</h2>

    <input
      type="text"
      v-model="searchQuery"
      placeholder="Search users by name"
      @input="filterUsers"
      class="search-bar"
    />

    <ul v-if="searchQuery && filteredUsers.length" class="dropdown">
      <li v-for="user in filteredUsers" :key="user.id" @click="selectUser(user)">
        {{ user.firstName }} {{ user.lastName }}
      </li>
    </ul>

    <div v-if="selectedUser">
      <p>Sending to: <strong>{{ selectedUser.firstName }} {{ selectedUser.lastName }}</strong></p>
      <textarea v-model="messageText" placeholder="Enter your message..."></textarea>
      <button @click="sendMessage">Send</button>
    </div>
  </div>
</template>

<script>
import ProfileService from "../services/ProfileService";
import MessagingService from "../services/MessagingService";

export default {
  data() {
    return {
      allUsers: [],
      filteredUsers: [],
      searchQuery: "",
      selectedUser: null,
      messageText: ""
    };
  },
  mounted() {
    ProfileService.getAllProfiles().then(response => {
      this.allUsers = response.data;
    });
  },
  methods: {
    filterUsers() {
      const query = this.searchQuery.toLowerCase();
      this.filteredUsers = this.allUsers.filter(user =>
        `${user.firstName} ${user.lastName}`.toLowerCase().includes(query)
      );
    },
    selectUser(user) {
      this.selectedUser = user;
      this.searchQuery = `${user.firstName} ${user.lastName}`;
      this.filteredUsers = [];
    },
    sendMessage() {
      if (!this.messageText || !this.selectedUser) return;

    const payload = {
      senderId: this.$store.state.user.id,
      receiverId: this.selectedUser.userId,
      messageText: this.messageText
    };

      console.log("Sending message:", payload);

      MessagingService.sendMessage(payload)
        .then(() => {
          alert("Message sent!");
          this.messageText = "";
        })
        .catch((err) => {
          console.error("Failed to send message", err);
          alert("Failed to send message.");
        })
      }
    }
  };
</script>

<style scoped>
.messages-view {
  max-width: 500px;
  margin: auto;
}

.search-bar {
  width: 100%;
  padding: 10px;
  margin-bottom: 5px;
  border: 1px solid #ccc;
  border-radius: 4px;
}

.dropdown {
  border: 1px solid #ccc;
  border-top: none;
  list-style: none;
  margin: 0;
  padding: 0;
  max-height: 150px;
  overflow-y: auto;
}

.dropdown li {
  padding: 10px;
  cursor: pointer;
  background: white;
}

.dropdown li:hover {
  background: #f0f0f0;
}

textarea {
  width: 100%;
  height: 100px;
  margin-top: 10px;
}

button {
  margin-top: 10px;
  padding: 10px;
}
</style>
