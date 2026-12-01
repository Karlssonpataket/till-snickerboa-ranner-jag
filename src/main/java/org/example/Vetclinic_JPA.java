package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Vetclinic_JPA {

    static void main() {
        // Skicka in miljövariablerna till Hibernate
        Map<String, String> envProps = new HashMap<>();
        envProps.put("jakarta.persistence.jdbc.user", System.getenv("MYSQL_USER"));
        envProps.put("jakarta.persistence.jdbc.password", System.getenv("MYSQL_PASS"));

        // Motsvarar DriverManager.getConnection(...)
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("vetclinic-pu", envProps);
             EntityManager em = emf.createEntityManager()) {

            // JPQL-fråga: "Pet" syftar på Java-klassen, inte tabellnamnet
            List<Pet> pets = em.createQuery("SELECT p FROM Pet p", Pet.class)
                    .setMaxResults(10) // Motsvarar LIMIT 10
                    .getResultList();

            // Samma utskrift som din ResultSet-loop
            for (Pet pet : pets) {
                System.out.println(pet.getPetId() + ": "
                        + pet.getName() + " "
                        + pet.getSpecies() + " "
                        + pet.getOwner());
            }
        }
    }
}