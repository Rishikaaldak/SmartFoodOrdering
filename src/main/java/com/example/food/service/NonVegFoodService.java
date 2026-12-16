package com.example.food.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class NonVegFoodService implements FoodService {

    @Override
    public FoodDetails getFoodDetails() {
        return new FoodDetails(
                "Non-Vegetarian",
                "Chicken Biryani",
                280,
                "Available"
        );
    }
}
