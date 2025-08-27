package org.example.read;

import org.example.model.CompanionPlant;

import java.util.List;

import static org.example.read.PlantDatabase.setupDatabase;

public class CompanionPlantMain {
    private final static String FILE = "C:\\Users\\rustam\\IdeaProjects\\allotment\\src\\main\\resources\\allotment.txt";

    public static void main(String[] args) {
        // will read FILE and add to DB file
        String filePath = FILE;

        CompanionPlantReader reader = new CompanionPlantReader();
        List<CompanionPlant> plants = reader.readPlantsFromFile(filePath);
//        List<String> name=plants.stream()
//                .map(CompanionPlant::getCommonName)
//                .peek(System.out::println)
//                .toList();

        setupDatabase();

        PlantDatabase db = new PlantDatabase();
        db.savePlantsToDatabase(plants);

        // Display data for verification
//        plants.forEach(System.out::println);
    }
}
