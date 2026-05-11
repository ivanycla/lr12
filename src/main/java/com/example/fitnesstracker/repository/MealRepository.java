package com.example.fitnesstracker.repository;

import com.example.fitnesstracker.model.Meal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface MealRepository extends JpaRepository<Meal, Long> {
    List<Meal> findByUserIdAndDateBetween(Long userId, LocalDate start, LocalDate end);
}