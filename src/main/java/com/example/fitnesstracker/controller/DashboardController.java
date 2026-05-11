package com.example.fitnesstracker.controller;

import com.example.fitnesstracker.model.User;
import com.example.fitnesstracker.service.MealService;
import com.example.fitnesstracker.service.TrainingService;
import com.example.fitnesstracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final UserService userService;
    private final MealService mealService;
    private final TrainingService trainingService;

    @GetMapping
    public String dashboard(Model model, Principal principal) {
        User user = userService.findByUsername(principal.getName()).orElseThrow();
        model.addAttribute("todayCalories", mealService.getTodayCalories(user));
        model.addAttribute("meals", mealService.getTodayMeals(user));
        model.addAttribute("trainings", trainingService.getTodayTrainings(user));
        return "dashboard";
    }
}