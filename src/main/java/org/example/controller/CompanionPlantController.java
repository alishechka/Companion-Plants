package org.example.controller;

import org.example.model.CompanionPlant;
import org.example.service.CompanionPlantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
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
    public String getPlantInfo(@RequestParam(required = false) String plantName, Model model) {
        CompanionPlant plant = null;
        List<CompanionPlant> plants = null;
        try {
            plants = service.getAllVeg();
            plant = service.getFullVeg(plantName);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        model.addAttribute("plants", plants);           // for dropdown
        model.addAttribute("plant", plant);           // for dropdown
        return "plant"; // your .html file
    }

//
//    @GetMapping("/{plant}/companion")
//    public String getCompanionPlantDetails(@PathVariable String plant) {
//        return service.getCompanionsForVeg(plant);
//    }

}
