package com.example.fitnesstracker.repository;

import com.example.fitnesstracker.model.Training;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface TrainingRepository extends JpaRepository<Training, Long> {
    List<Training> findByUserIdAndDateBetween(Long userId, LocalDate start, LocalDate end);
}