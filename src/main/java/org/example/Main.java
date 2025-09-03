package org.example;

import org.example.model.CompanionPlant;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {
    private final static String FILE = "C:\\Users\\rustam\\IdeaProjects\\allotment\\src\\main\\resources\\allotment.txt";
    private final static String FILEtemp = "C:\\Users\\rustam\\IdeaProjects\\allotment\\src\\main\\resources\\allotmenttemp.txt";

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
//        cleanTextFromSquareBrackets(FILEtemp, FILE);
//        getCompanionsForVeg("Potato");
//        try {
//            CompanionPlant potato = getFullVeg("Potato");
//            System.out.println(potato);
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
    }
}
