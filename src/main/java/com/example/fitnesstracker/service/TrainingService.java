package com.example.fitnesstracker.service;

import com.example.fitnesstracker.dto.TrainingDto;
import com.example.fitnesstracker.model.Training;
import com.example.fitnesstracker.model.User;
import java.util.List;

public interface TrainingService {
    Training addTraining(TrainingDto dto, User user);
    List<Training> getTodayTrainings(User user);
    List<Training> getTrainingsForWeek(User user);
}