package com.example.fitnesstracker.service;

import com.example.fitnesstracker.dto.ExerciseDto;
import com.example.fitnesstracker.dto.TrainingDto;
import com.example.fitnesstracker.model.Exercise;
import com.example.fitnesstracker.model.Training;
import com.example.fitnesstracker.model.User;
import com.example.fitnesstracker.repository.TrainingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainingServiceImpl implements TrainingService {
    private final TrainingRepository trainingRepository;

    @Override
    public Training addTraining(TrainingDto dto, User user) {
        Training training = new Training();
        training.setUser(user);
        training.setDate(LocalDate.now());
        training.setDescription(dto.getDescription());

        if (dto.getExercises() != null) {
            for (ExerciseDto exDto : dto.getExercises()) {
                Exercise exercise = new Exercise();
                exercise.setTraining(training);
                exercise.setName(exDto.getName());
                exercise.setSets(exDto.getSets());
                exercise.setReps(exDto.getReps());
                exercise.setWeight(exDto.getWeight());
                training.getExercises().add(exercise);
            }
        }
        return trainingRepository.save(training);
    }

    @Override
    public List<Training> getTodayTrainings(User user) {
        return trainingRepository.findByUserIdAndDateBetween(user.getId(), LocalDate.now(), LocalDate.now());
    }

    @Override
    public List<Training> getTrainingsForWeek(User user) {
        return trainingRepository.findByUserIdAndDateBetween(user.getId(), LocalDate.now().minusDays(7), LocalDate.now());
    }
}