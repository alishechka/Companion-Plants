package org.example.service;

import org.example.model.CompanionPlant;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static org.example.model.CompanionPlant.plantsToList;

@Service
public class CompanionPlantService {
    private static final String DB_URL = "jdbc:sqlite:plants.db";

    public String getCompanionsForVeg(String plantName) {
        try {
            String companions = getCompanionsForVegFromDB(plantName);
            if (companions != null && !companions.isEmpty()) {
                System.out.println("Good companions for " + plantName + ": " + companions);
            } else {
                System.out.println("No good companion data found for: " + plantName);
            }
            return companions;
        } catch (SQLException e) {
            e.printStackTrace();
            return "";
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

    public CompanionPlant getFullVeg(String name) throws SQLException {
        String query = "SELECT * FROM plants WHERE common_name = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new CompanionPlant(
                        rs.getString("common_name"),
                        rs.getString("scientific_name"),
                        plantsToList(rs.getString("helps")),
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

    public List<CompanionPlant> getAllVeg() throws SQLException {
        String query = "SELECT * FROM plants";
        List<CompanionPlant> result = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(query)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                result.add(new CompanionPlant(
                        rs.getString("common_name"),
                        rs.getString("scientific_name"),
                        plantsToList(rs.getString("helps")),
                        rs.getString("helped_by"),
                        rs.getString("attracts"),
                        rs.getString("repels_distracts"),
                        rs.getString("avoid"),
                        rs.getString("comments")
                ));
            }
        }
        return result;
    }
}
