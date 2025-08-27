package org.example.read;

import java.io.*;
import java.sql.*;
import java.util.Arrays;

public class PlantDataImporter {
    private final static String FILE = "C:\\Users\\rustam\\IdeaProjects\\allotment\\src\\main\\resources\\allotment.txt";

    // Database connection details
    private static final String DB_URL = "jdbc:sqlite:plants.db";

    public static void main(String[] args) {

        // Initialize database and table
        setupDatabase();

        // Read file and store data in DB
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                // Skip header line
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                // Split tab-separated values
                String[] columns = line.split("\t");
                // Ensure at least 8 columns for the expected format
                columns = Arrays.copyOf(columns, 8);

                // Insert data into the database
                insertPlantData(
                        columns[0], // Common name
                        columns[1], // Scientific name
                        columns[2], // Helps
                        columns[3], // Helped by
                        columns[4], // Attracts
                        columns[5], // Repels/Distraction
                        columns[6], // Avoid
                        columns[7]  // Comments
                );
            }

            System.out.println("Data import completed.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void setupDatabase() {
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

    private static void insertPlantData(String commonName, String scientificName, String helps,
                                        String helpedBy, String attracts, String repelsDistracts,
                                        String avoid, String comments) {
        String insertSQL = "INSERT INTO plants (common_name, scientific_name, helps, helped_by, attracts, repels_distracts, avoid, comments)"
                + " VALUES (?, ?, ?, ?, ?, ?, ?, ?);";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

            pstmt.setString(1, commonName);
            pstmt.setString(2, scientificName);
            pstmt.setString(3, helps);
            pstmt.setString(4, helpedBy);
            pstmt.setString(5, attracts);
            pstmt.setString(6, repelsDistracts);
            pstmt.setString(7, avoid);
            pstmt.setString(8, comments);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


