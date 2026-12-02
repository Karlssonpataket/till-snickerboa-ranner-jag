package org.example;

import jakarta.persistence.*;

    @Entity
    @Table(name = "pet")
    public class Pet {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "pet_id")
        private Integer petId;

        @Column(name = "name")
        private String name;

        @Column(name = "species")
        private String species;

        @Column(name = "owner")
        private Integer owner;


        public Pet() {
        }

        public int getPetId() {
            return petId;
        }

        public String getName() {
            return name;
        }

        public String getSpecies() {
            return species;
        }

        public int getOwner() {
            return owner;
        }
    }

