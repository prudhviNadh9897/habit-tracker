package com.prudhvi.daily.habitTracker.controller;

import com.prudhvi.daily.habitTracker.models.User;
import com.prudhvi.daily.habitTracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Collections;


/*
* Can be removed if email based login is not needed
* just for development
* */
@Controller
public class EmailAuthController {

    @Autowired
    private UserService userService;

    /*
    * This service will allow user to login with email for demo purpose
    *
    * */
    @PostMapping("/email-login")
    public String emailLogin(@RequestParam String email, @RequestParam String name, HttpServletRequest request) {
        // Input validation
        if (email == null || email.trim().isEmpty() || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        if (name == null || name.trim().isEmpty() || name.length() > 50) {
            throw new IllegalArgumentException("Name must be between 1-50 characters");
        }
        
        User user = userService.createOrGetUser(email.trim(), name.trim(), "email");
        
        // Create authentication token with user as principal
        UsernamePasswordAuthenticationToken auth = 
            new UsernamePasswordAuthenticationToken(user, null, Collections.emptyList());
        SecurityContextHolder.getContext().setAuthentication(auth);
        
        // Save authentication in session
        request.getSession().setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());
        
        System.out.println("Demo login successful for user: " + user.getUserEmail() + " ID: " + user.getUserId());
        return "redirect:/dashboard";
    }
}