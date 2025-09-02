# EzerConnect – Minimum Viable Product (MVP)

| Num  | Feature               | Description                            | View                        | Endpoint                              |
| -- | --------------------- | -------------------------------------- | --------------------------- | ------------------------------------- |
| 1  | View Profile          | I can view my personal profile data        | `ProfileView.vue`           | `GET /profiles/{id}`                  |
| 2  | Edit Profile          | I can Edit and update profile info           | `ProfileEditView.vue`       | `PUT /profiles`                       |
| 3  | Browse Pregnant Users | I can see "Moms Near You" list               | `HomeView.vue`              | `GET /profiles/users/pregnant`        |
| 4  | Browse Events         | I can see events and RSVP to them            | `HomeView.vue` + `Card.vue` | `GET /events`                         |
| 5  | View My Appointments  | See a list of upcoming appointments    | `AppointmentsView.vue`      | `GET /appointments/all`               |
| 6  | Send Messages         | Send messages to other users           | `MessagesView.vue`          | `POST /messages`                      |
| 7  | Search Users          | Filter professionals by name/specialty | `SearchView.vue`            | Frontend search on list               |

