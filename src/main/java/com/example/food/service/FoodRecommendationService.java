package com.example.food.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class FoodRecommendationService {

    @Autowired
    private FoodService defaultFoodService;

    @Autowired
    @Qualifier("vegFoodService")
    private FoodService vegFoodService;

    @Autowired
    @Lazy
    @Qualifier("nonVegFoodService")
    private FoodService nonVegFoodService;

    public FoodDetails getDefaultFood() {
        return defaultFoodService.getFoodDetails();
    }

    public FoodDetails getVegFood() {
        return vegFoodService.getFoodDetails();
    }

    public FoodDetails getNonVegFood() {
        return nonVegFoodService.getFoodDetails();
    }

    public FoodDetails getRecommendation() {
        return nonVegFoodService.getFoodDetails();
    }
}
