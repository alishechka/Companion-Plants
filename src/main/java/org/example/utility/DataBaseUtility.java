package org.example.utility;

import java.io.*;

public class DataBaseUtility {
    //    private final static String FILE = "C:\\Users\\rustam\\IdeaProjects\\allotment\\src\\main\\resources\\allotment.txt";
//    private final static String FILEtemp = "C:\\Users\\rustam\\IdeaProjects\\allotment\\src\\main\\resources\\allotmenttemp.txt";
//      cleanTextFromSquareBrackets(FILEtemp, FILE);
    public static void cleanTextFromSquareBrackets(String original, String cleaned) {
        try (BufferedReader br = new BufferedReader(new FileReader(original));
             BufferedWriter bw = new BufferedWriter(new FileWriter(cleaned))) {

            String line;
            while ((line = br.readLine()) != null) {
                // Clean line by removing square brackets and numbers
                String cleanedLine = line.replaceAll("\\[\\d+\\]", "");
                bw.write(cleanedLine);
                bw.newLine();
            }

            System.out.println("Data cleaning complete. Output written to " + cleaned);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
