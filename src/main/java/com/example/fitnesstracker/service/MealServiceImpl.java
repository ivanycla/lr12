package com.example.fitnesstracker.service;

import com.example.fitnesstracker.dto.MealDto;
import com.example.fitnesstracker.model.Meal;
import com.example.fitnesstracker.model.User;
import com.example.fitnesstracker.repository.MealRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MealServiceImpl implements MealService {
    private final MealRepository mealRepository;

    @Override
    public Meal addMeal(MealDto dto, User user) {
        Meal meal = new Meal();
        meal.setUser(user);
        meal.setDate(LocalDate.now());
        meal.setDescription(dto.getDescription());
        meal.setCalories(dto.getCalories());
        meal.setProteins(dto.getProteins());
        meal.setFats(dto.getFats());
        meal.setCarbs(dto.getCarbs());
        return mealRepository.save(meal);
    }

    @Override
    public List<Meal> getTodayMeals(User user) {
        return mealRepository.findByUserIdAndDateBetween(user.getId(), LocalDate.now(), LocalDate.now());
    }

    @Override
    public double getTodayCalories(User user) {
        return getTodayMeals(user).stream().mapToDouble(Meal::getCalories).sum();
    }
}