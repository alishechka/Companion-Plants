package org.example.read;

import org.example.model.CompanionPlant;

import java.sql.*;
import java.util.List;

import static org.example.model.CompanionPlant.plantsToString;

public class PlantDatabase {

    private static final String DB_URL = "jdbc:sqlite:plants.db";

    public static void setupDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {

            String createTableSQL = "CREATE TABLE IF NOT EXISTS plants ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "common_name TEXT,"
                    + "scientific_name TEXT,"
                    + "helps TEXT,"
                    + "helped_by TEXT,"
                    + "attracts TEXT,"
                    + "repels_distracts TEXT,"
                    + "avoid TEXT,"
                    + "comments TEXT"
                    + ");";

            stmt.execute(createTableSQL);
            System.out.println("Database and table setup completed.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void savePlantsToDatabase(List<CompanionPlant> plants) {
        String insertSQL = "INSERT INTO plants (common_name, scientific_name, helps, helped_by, attracts, repels_distracts, avoid, comments) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

            for (CompanionPlant plant : plants) {
                pstmt.setString(1, plant.getCommonName());
                pstmt.setString(2, plant.getScientificName());
                pstmt.setString(3, plantsToString(plant.getHelps()));
                pstmt.setString(4, plant.getHelpedBy());
                pstmt.setString(5, plant.getAttracts());
                pstmt.setString(6, plant.getRepelsOrDisrupts());
                pstmt.setString(7, plant.getAvoid());
                pstmt.setString(8, plant.getComments());

                pstmt.executeUpdate();
            }

            System.out.println("Data successfully saved to the database!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

