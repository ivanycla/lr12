package com.example.fitnesstracker.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class TrainingDto {
    @NotBlank
    private String description;
    private List<ExerciseDto> exercises = new ArrayList<>();
}

