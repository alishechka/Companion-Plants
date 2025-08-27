package org.example;

import org.example.model.CompanionPlant;

import java.sql.*;

import static org.example.service.CompanionPlantService.getCompanionsForVeg;
import static org.example.service.CompanionPlantService.getFullVeg;

public class Main {
    private final static String FILE = "C:\\Users\\rustam\\IdeaProjects\\allotment\\src\\main\\resources\\allotment.txt";
    private final static String FILEtemp = "C:\\Users\\rustam\\IdeaProjects\\allotment\\src\\main\\resources\\allotmenttemp.txt";

    public static void main(String[] args) {
//        cleanTextFromSquareBrackets(FILEtemp, FILE);
        getCompanionsForVeg("Potato");
        try {
            CompanionPlant potato = getFullVeg("Potato");
            System.out.println(potato);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
