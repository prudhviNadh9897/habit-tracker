package com.prudhvi.daily.habitTracker.ExceptionHandlers;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public String handleGeneralError(Exception e, Model model) {
        model.addAttribute("error", "Something went wrong. Please try again.");
        return "error";
    }

    @ExceptionHandler(NoSuchElementException.class)
    public String handleNotFound(Exception e, Model model) {
        model.addAttribute("error", "Habit not found.");
        return "error";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleBadRequest(Exception e, Model model) {
        model.addAttribute("error", "Invalid request. Please check your input.");
        return "error";
    }
}
