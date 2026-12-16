package com.example.food.controller;

import com.example.food.service.FoodDetails;
import com.example.food.service.FoodRecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FoodController {

    @Autowired
    private FoodRecommendationService foodRecommendationService;

    @GetMapping("/food/default")
    public FoodDetails getDefaultFood() {
        return foodRecommendationService.getDefaultFood();
    }

    @GetMapping("/food/veg")
    public FoodDetails getVegFood() {
        return foodRecommendationService.getVegFood();
    }

    @GetMapping("/food/nonveg")
    public FoodDetails getNonVegFood() {
        return foodRecommendationService.getNonVegFood();
    }

    @GetMapping("/food/recommendation")
    public FoodDetails getRecommendation() {
        return foodRecommendationService.getRecommendation();
    }
}
