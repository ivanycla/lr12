package com.example.fitnesstracker.controller;

import com.example.fitnesstracker.dto.TrainingDto;
import com.example.fitnesstracker.model.User;
import com.example.fitnesstracker.service.TrainingService;
import com.example.fitnesstracker.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/training")
@RequiredArgsConstructor
public class TrainingController {
    private final TrainingService trainingService;
    private final UserService userService;

    @GetMapping("/add")
    public String addTrainingForm(Model model) {
        model.addAttribute("trainingDto", new TrainingDto());
        return "add-training";
    }

    @PostMapping("/add")
    public String addTraining(@Valid @ModelAttribute("trainingDto") TrainingDto dto,
                              BindingResult result, Principal principal) {
        if (result.hasErrors()) return "add-training";
        User user = userService.findByUsername(principal.getName()).orElseThrow();
        trainingService.addTraining(dto, user);
        return "redirect:/dashboard";
    }
}