package com.prudhvi.daily.habitTracker.repository;

import com.prudhvi.daily.habitTracker.models.UserHabitLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface UserHabitLogRepository extends JpaRepository<UserHabitLog, Long> {

    List<UserHabitLog> findByUserIdAndLogDate(Long userId, LocalDate logDate);
    List<UserHabitLog> findByUserId(Long userId);
    
    @Query("SELECT uhl FROM UserHabitLog uhl JOIN Habit h ON uhl.habitId = h.habitId WHERE uhl.userId = ?1 AND uhl.logDate = ?2")
    List<UserHabitLog> findUserHabitsWithDetails(Long userId, LocalDate logDate);
}
