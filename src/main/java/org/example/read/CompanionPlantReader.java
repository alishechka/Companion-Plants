package org.example.read;

import org.example.model.CompanionPlant;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CompanionPlantReader {

    public List<CompanionPlant> readPlantsFromFile(String filePath) {
        List<CompanionPlant> plants = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine(); // Skip the header
            String line;

            while ((line = br.readLine()) != null) {
                String[] columns = line.split("\t", -1);
                if (columns.length != 8) {
                    System.out.println("WARNING: missing columns for: "+columns[0]);
                    continue;
                }

                CompanionPlant plant = new CompanionPlant();
                plant.setCommonName(columns[0].trim());
                plant.setScientificName(columns[1].trim());
                plant.setHelps(columns[2].trim());
                plant.setHelpedBy(columns[3].trim());
                plant.setAttracts(columns[4].trim());
                plant.setRepelsOrDisrupts(columns[5].trim());
                plant.setAvoid(columns[6].trim());
                plant.setComments(columns[7]);

                plants.add(plant);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return plants;
    }
}
