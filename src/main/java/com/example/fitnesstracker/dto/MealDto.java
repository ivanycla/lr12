package com.example.fitnesstracker.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class MealDto {
    @NotBlank
    private String description;

    @Positive private double calories;
    @Positive private double proteins;
    @Positive private double fats;
    @Positive private double carbs;
}