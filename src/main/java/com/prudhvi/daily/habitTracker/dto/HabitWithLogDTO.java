package com.prudhvi.daily.habitTracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HabitWithLogDTO {
    private Long logId;
    private Long habitId;
    private String habitName;
    private Long userId;
    private LocalDate logDate;
    private Boolean completed;
    private String notes;
}