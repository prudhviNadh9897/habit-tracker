package com.prudhvi.daily.habitTracker.controller;

import com.prudhvi.daily.habitTracker.dto.HabitWithLogDTO;
import com.prudhvi.daily.habitTracker.models.User;
import com.prudhvi.daily.habitTracker.models.UserHabitLog;
import com.prudhvi.daily.habitTracker.service.AuthService;
import com.prudhvi.daily.habitTracker.service.HabitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/habits")
public class HabitController {

    @Autowired
    private HabitService habitService;
    
    @Autowired
    private AuthService authService;

    @GetMapping("/date/{date}")
    public List<HabitWithLogDTO> getHabitsForDate(@PathVariable String date) {
        Long userId = authService.getCurrentUserId();
        LocalDate localDate = LocalDate.parse(date);
        return habitService.getHabitsForDate(userId, localDate);
    }

    @GetMapping("/today")
    public List<HabitWithLogDTO> getTodayHabits() {
        Long userId = authService.getCurrentUserId();
        return habitService.getTodayHabits(userId);
    }

    @PostMapping("/add")
    public UserHabitLog addHabit(@RequestParam String habitName, @RequestParam String date) {
        // Input validation
        if (habitName == null || habitName.trim().isEmpty() || habitName.length() > 100) {
            throw new IllegalArgumentException("Habit name must be between 1-100 characters");
        }
        
        Long userId = authService.getCurrentUserId();
        LocalDate localDate = LocalDate.parse(date);
        return habitService.addCustomHabit(userId, habitName.trim(), localDate);
    }

    @PutMapping("/{logId}/cycle")
    public UserHabitLog cycleHabitStatus(@PathVariable Long logId) {
        return habitService.cycleHabitStatus(logId);
    }

    @PutMapping("/{logId}/notes")
    public UserHabitLog updateNotes(@PathVariable Long logId, @RequestParam String notes) {
        // Input validation for notes
        if (notes != null && notes.length() > 500) {
            throw new IllegalArgumentException("Notes must be less than 500 characters");
        }
        
        return habitService.updateNotes(logId, notes != null ? notes.trim() : null);
    }
    
    @DeleteMapping("/{logId}")
    public void removeHabit(@PathVariable Long logId) {
        habitService.removeHabit(logId);
    }

    @GetMapping("/user-info")
    public Map<String, Object> getUserInfo() {
        Long userId = authService.getCurrentUserId();
        User user = authService.getCurrentUser();
        return Map.of(
                "userId", userId,
                "email", user != null ? user.getUserEmail() : "unknown@user.com",
                "name", user != null ? user.getUserName() : "Unknown User",
                "provider", user != null ? user.getProvider() : "demo"
        );
    }


}