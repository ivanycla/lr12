package com.example.fitnesstracker.controller;

import com.example.fitnesstracker.dto.MealDto;
import com.example.fitnesstracker.model.User;
import com.example.fitnesstracker.service.MealService;
import com.example.fitnesstracker.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/meal")
@RequiredArgsConstructor
public class MealController {
    private final MealService mealService;
    private final UserService userService;

    @GetMapping("/add")
    public String addMealForm(Model model) {
        model.addAttribute("mealDto", new MealDto());
        return "add-meal";
    }

    @PostMapping("/add")
    public String addMeal(@Valid @ModelAttribute("mealDto") MealDto dto,
                          BindingResult result, Principal principal) {
        if (result.hasErrors()) return "add-meal";
        User user = userService.findByUsername(principal.getName()).orElseThrow();
        mealService.addMeal(dto, user);
        return "redirect:/dashboard";
    }
}