package com.example.fitnesstracker.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ExerciseDto {
    @NotBlank
    private String name;
    private int sets;
    private int reps;
    private double weight;
}