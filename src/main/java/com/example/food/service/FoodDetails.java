package com.example.food.service;

public record FoodDetails(
        String foodType,
        String foodName,
        int price,
        String availability
) {
}
