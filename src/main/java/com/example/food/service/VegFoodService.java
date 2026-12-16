package com.example.food.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class VegFoodService implements FoodService {

    @Override
    public FoodDetails getFoodDetails() {
        return new FoodDetails(
                "Vegetarian",
                "Paneer Butter Masala",
                220,
                "Available"
        );
    }
}
