package org.example.service;

import org.example.model.CompanionPlant;

import java.sql.*;

public class CompanionPlantService {
    private static final String DB_URL = "jdbc:sqlite:plants.db";

    public static void getCompanionsForVeg(String plantName) {
        try {
            String companions = getCompanionsForVegFromDB(plantName);
            if (companions != null && !companions.isEmpty()) {
                System.out.println("Good companions for " + plantName + ": " + companions);
            } else {
                System.out.println("No good companion data found for: " + plantName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static String getCompanionsForVegFromDB(String name) throws SQLException {
        String query = "SELECT Helps FROM plants WHERE common_name = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getString("helps");
            }
        }
        return null;
    }

    public static CompanionPlant getFullVeg(String name) throws SQLException {
        String query = "SELECT * FROM plants WHERE common_name = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new CompanionPlant(
                        rs.getString("common_name"),
                        rs.getString("scientific_name"),
                        rs.getString("helps"),
                        rs.getString("helped_by"),
                        rs.getString("attracts"),
                        rs.getString("repels_distracts"),
                        rs.getString("avoid"),
                        rs.getString("comments")
                );
            }
        }
        return null;
    }
}
