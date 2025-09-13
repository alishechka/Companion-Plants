package org.example.controller;

import org.example.model.CompanionPlant;
import org.example.service.CompanionPlantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class CompanionPlantController {

    private final CompanionPlantService service;

    public CompanionPlantController(CompanionPlantService companionPlantService) {
        this.service = companionPlantService;
    }

    @RequestMapping("/plants")
    public String index(Model model) {
        try {
            List<CompanionPlant> veg = service.getAllVeg();
            model.addAttribute("plants", veg);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return "plants";
    }

    @GetMapping("/plant")
    public String getPlantInfo2(@RequestParam(required = false) String plantName2, Model model) {
        List<CompanionPlant> plants;
        CompanionPlant plant = null;
        List<CompanionPlant> filteredPlants = new ArrayList<>();

        try {
            plants = service.getAllVeg();
            if (plantName2 != null && !plantName2.isBlank()) {
                plant = service.getFullVeg(plantName2);

                for (CompanionPlant companionPlant : plants) {
                    for (String help : plant.getHelps()) {
                        if (companionPlant.getCommonName().toLowerCase().contains(help.toLowerCase()) ||
                                help.toLowerCase().contains(companionPlant.getCommonName().toLowerCase()) ) {
                            filteredPlants.add(companionPlant);
                        }
                    }
                }
            } else {
                filteredPlants = plants;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        model.addAttribute("plants2", filteredPlants);
        model.addAttribute("plant2", plant);
        model.addAttribute("allPlants", plants);

        return "plant";
    }
}
