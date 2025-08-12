package com.prudhvi.daily.habitTracker.repository;

import com.prudhvi.daily.habitTracker.models.Habit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HabitMasterRepository extends JpaRepository<Habit, Long> {
    Optional<Habit> findByHabitName(String habitName);
    List<Habit> findByIsDefault(Boolean isDefault);
}