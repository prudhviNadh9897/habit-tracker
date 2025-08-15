package com.prudhvi.daily.habitTracker.service;



import com.prudhvi.daily.habitTracker.dto.HabitWithLogDTO;
import com.prudhvi.daily.habitTracker.models.Habit;
import com.prudhvi.daily.habitTracker.models.UserHabitLog;
import com.prudhvi.daily.habitTracker.repository.HabitMasterRepository;
import com.prudhvi.daily.habitTracker.repository.UserHabitLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class HabitService {

    @Autowired
    private HabitMasterRepository habitMasterRepository;
    
    @Autowired
    private UserHabitLogRepository userHabitLogRepository;

    private static final List<String> DEFAULT_HABITS = Arrays.asList(
            "Make bed after waking up",
            "Drink 8 glasses of water",
            "Exercise for 30 minutes",
            "Read for 20 minutes",
            "Meditate for 10 minutes",
            "Sleep by 11 PM",
            "Eat healthy breakfast",
            "Talk to some friend or family",
            "Learn a skill for 25 mins",
            "No social media for 1 hour"
    );

    /*
    * Method to create default habits if not present
    * and map them to users
    * */
    public void createDefaultHabits(Long userId) {
        // First ensure default habits exist in master table
        DEFAULT_HABITS.forEach(habitName -> habitMasterRepository.findByHabitName(habitName)
            .orElseGet(() -> habitMasterRepository.save(new Habit(null, habitName, true))));
        
        // Create user logs for default habits
        List<Habit> defaultHabits = habitMasterRepository.findByIsDefault(true);
        defaultHabits.forEach(habit -> {
            UserHabitLog log = new UserHabitLog();
            log.setUserId(userId);
            log.setHabitId(habit.getHabitId());
            log.setLogDate(LocalDate.now());
            log.setCompleted(null);
            userHabitLogRepository.save(log);
        });
    }

    /*
    * Method to fetch Habits for a specific date and for a user
    * if habits are not found, Habits will be created based on previous habits
    * For new users with no previous data, returns empty list*/
    public List<HabitWithLogDTO> getHabitsForDate(Long userId, LocalDate date) {
        List<UserHabitLog> habitLogs = userHabitLogRepository.findByUserIdAndLogDate(userId, date);
        
        // If no habits exist for this date
        if (habitLogs.isEmpty()) {
            // Check if user has any previous habit data
            List<UserHabitLog> userPreviousLogs = userHabitLogRepository.findByUserId(userId);
            
            // If new user with no previous data, return empty list
            if (userPreviousLogs.isEmpty()) {
                return List.of();
            }
            
            // Otherwise create habits from previous data
            createHabitsForNewDate(userId, date);
            habitLogs = userHabitLogRepository.findByUserIdAndLogDate(userId, date);
        }
        
        return habitLogs.stream().map(log -> {
            Habit habit = habitMasterRepository.findById(log.getHabitId()).orElse(null);
            return new HabitWithLogDTO(
                log.getLogId(),
                log.getHabitId(),
                habit != null ? habit.getHabitName() : "Unknown",
                log.getUserId(),
                log.getLogDate(),
                log.getCompleted(),
                log.getNotes()
            );
        }).collect(Collectors.toList());
    }

    /*
    * to fetch today's habits of user
    * */
    public List<HabitWithLogDTO> getTodayHabits(Long userId) {
        return getHabitsForDate(userId, LocalDate.now());
    }

    public UserHabitLog addCustomHabit(Long userId, String habitName, LocalDate date) {
        // Find or create habit in master table
        Habit habit = habitMasterRepository.findByHabitName(habitName)
            .orElseGet(() -> habitMasterRepository.save(new Habit(null, habitName, false)));
        
        // Create user log
        UserHabitLog log = new UserHabitLog();
        log.setUserId(userId);
        log.setHabitId(habit.getHabitId());
        log.setLogDate(date);
        log.setCompleted(null);
        return userHabitLogRepository.save(log);
    }

    public UserHabitLog cycleHabitStatus(Long logId) {
        UserHabitLog log = userHabitLogRepository.findById(logId)
                .orElseThrow(() -> new NoSuchElementException("Habit not found with ID: " + logId));
        if (log.getCompleted() == null) {
            log.setCompleted(true);
        } else if (log.getCompleted()) {
            log.setCompleted(false);
        } else {
            log.setCompleted(null);
        }
        return userHabitLogRepository.save(log);
    }

    public UserHabitLog updateNotes(Long logId, String notes) {
        UserHabitLog log = userHabitLogRepository.findById(logId)
                .orElseThrow(() -> new NoSuchElementException("Habit not found with ID: " + logId));

        log.setNotes(notes);
        return userHabitLogRepository.save(log);
    }
    
    private void createHabitsForNewDate(Long userId, LocalDate date) {
        // Get all unique habits this user has ever used
        List<UserHabitLog> userLogs = userHabitLogRepository.findByUserId(userId);
        List<Long> habitIds = userLogs.stream()
            .map(UserHabitLog::getHabitId)
            .distinct().toList();
        
        // Create logs for this date with all user's habits
        habitIds.forEach(habitId -> {
            UserHabitLog log = new UserHabitLog();
            log.setUserId(userId);
            log.setHabitId(habitId);
            log.setLogDate(date);
            log.setCompleted(null);
            userHabitLogRepository.save(log);
        });
    }
    
    public void removeHabit(Long logId) {
        if (!userHabitLogRepository.existsById(logId)) {
            throw new NoSuchElementException("Habit not found with ID: " + logId);
        }
        userHabitLogRepository.deleteById(logId);
    }
}