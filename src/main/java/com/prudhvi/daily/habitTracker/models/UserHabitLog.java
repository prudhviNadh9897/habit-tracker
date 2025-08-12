package com.prudhvi.daily.habitTracker.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "user_habit_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserHabitLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long habitId;

    @Column(nullable = false)
    private LocalDate logDate;

    private Boolean completed; // null = not set, true = completed, false = failed

    private String notes;
}
