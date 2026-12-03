package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Vetclinic_JDBC {

    static final String url = "jdbc:mysql://localhost:3307/vetclinic";
    static String username = System.getenv("MYSQL_USER");
    static String password = System.getenv("MYSQL_PASS");

    static void main() {
        // C 7.


        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            String sql = "select pet_id, name, species, owner from pet limit 10";
            // Jag satte 10 som limit här för att få in det som vana att inte hämta alla rader.

            try (Statement statement = conn.createStatement();
                 ResultSet result = statement.executeQuery(sql)) {

                while (result.next()) {
                    System.out.println(result.getInt(1) + ": "
                            + result.getString(2) + " "
                            + result.getString(3) + " "
                            + result.getInt(4));

                }

            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        findPetsByName(IO.readln("skriv in Husdjurets namn:"));

    }
    // C 8.
    static void findPetsByName(String name) {
            String sql = "SELECT * FROM vetclinic.pet WHERE name LIKE ?";

            try (Connection conn = DriverManager.getConnection(url, username, password);
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setString(1, name);

                try (ResultSet result = stmt.executeQuery()) {

                    while (result.next()) {
                        System.out.println(result.getInt(1) + ": "
                                + result.getString(2) + " "
                                + result.getString(3) + " "
                                + result.getInt(4));

                    }
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

}