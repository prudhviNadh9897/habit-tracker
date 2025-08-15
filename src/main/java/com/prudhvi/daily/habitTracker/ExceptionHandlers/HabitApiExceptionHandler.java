package com.prudhvi.daily.habitTracker.ExceptionHandlers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class HabitApiExceptionHandler {


        @ExceptionHandler(Exception.class)
        public ResponseEntity<Map<String, String>> handleApiError(Exception e) {
            Map<String, String> error = Map.of("error", "Unable to process request");
            return ResponseEntity.status(500).body(error);
        }

        @ExceptionHandler(NoSuchElementException.class)
        public ResponseEntity<Map<String, String>> handleNotFound(Exception e) {
            Map<String, String> error = Map.of("error", "Habit not found");
            return ResponseEntity.status(404).body(error);
        }

        @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<Map<String, String>> handleBadRequest(Exception e) {
            Map<String, String> error = Map.of("error", "Invalid request data");
            return ResponseEntity.status(400).body(error);
        }
    }

