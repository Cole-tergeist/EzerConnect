<template>
  <p style="color: red;">[Card.vue] TYPE: {{ type }}</p>
<pre>{{ card }}</pre>

    <section>
      <h2>Available Classes</h2>
      <div class="card-container">
      
        <Card
          v-for="classItem in classes"
          :key="classItem.id"
          :card="classItem"
          type="class"
          @rsvp="rsvp"
        />
    </div>
    </section>
  </template>
  
  <script>
  import ClassesService from '../services/ClassesService';
  
  export default {
    name:'ClassView',
    data() {
      return {
        classes: []
      };
    },
    mounted() {
      ClassesService.getAllClasses().then(response => {
        console.log("Classes loaded from API:", response.data);
        this.classes = response.data;
      });
    },
    methods: {
      rsvp(classId) {
        const userId = this.$store.state.user.id;
        ClassesService.rsvpToClass(classId, userId).then(() => {
          alert("RSVP successful!");
        });
      }
    }
  }
  </script>

  <style scoped>

  </style>
  