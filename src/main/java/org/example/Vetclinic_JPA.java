package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;
import org.hibernate.cfg.AvailableSettings;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Vetclinic_JPA {

    static void main() {
        //C 7.

        PersistenceConfiguration config = new PersistenceConfiguration("mysql")
                .managedClass(Pet.class)
                .property("hibernate.show_sql", "true")
                .property("hibernate.format_sql", "true")
                .property("hibernate.highlight_sql","true")
                .property("jakarta.persistence.jdbc.url", System.getenv("MYSQL_URL"))
                .property("jakarta.persistence.jdbc.user", System.getenv("MYSQL_USER"))
                .property("jakarta.persistence.jdbc.password", System.getenv("MYSQL_PASS"));



        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(config);
             EntityManager em = emf.createEntityManager()) {


            List<Pet> pets = em.createQuery("SELECT p FROM Pet p", Pet.class)
                    .setMaxResults(10)
                    .getResultList();


            for (Pet pet : pets) {
                System.out.println(pet.getPetId() + ": "
                        + pet.getName() + " "
                        + pet.getSpecies() + " "
                        + pet.getOwner());
            }
        }
    }
}