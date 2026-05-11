package com.example.fitnesstracker.service;

import com.example.fitnesstracker.dto.MealDto;
import com.example.fitnesstracker.model.Meal;
import com.example.fitnesstracker.model.User;
import java.util.List;

public interface MealService {
    Meal addMeal(MealDto dto, User user);
    List<Meal> getTodayMeals(User user);
    double getTodayCalories(User user);
}