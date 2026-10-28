    package rw.auca.niti_tracker.entity;

    import jakarta.persistence.*;
    import java.util.UUID;

    @Entity
    @Table(name = "venue")
    public class Venue {

        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        private UUID id;

        private Integer roomNumber;

        private String name;

        public Venue() {
        }

        public Venue(Integer roomNumber, String name) {
            this.roomNumber = roomNumber;
            this.name = name;
        }

        public UUID getId() {
            return id;
        }

        public void setId(UUID id) {
            this.id = id;
        }

        public Integer getRoomNumber() {
            return roomNumber;
        }

        public void setRoomNumber(Integer roomNumber) {
            this.roomNumber = roomNumber;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
