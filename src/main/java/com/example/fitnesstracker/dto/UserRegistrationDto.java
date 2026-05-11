package com.example.fitnesstracker.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserRegistrationDto {
    @NotBlank
    private String username;

    @NotBlank
    @Size(min = 6)
    private String password;

    @Positive private double weight;
    @Positive private int height;
    @Positive private int age;
    private String goal;
}