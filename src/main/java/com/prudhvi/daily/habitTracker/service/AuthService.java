package com.prudhvi.daily.habitTracker.service;

import com.prudhvi.daily.habitTracker.models.User;
import com.prudhvi.daily.habitTracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public Long getCurrentUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        
        if (auth != null && auth.getPrincipal() instanceof User user) {
            System.out.println("Found user: " + user.getUserEmail() + " with ID: " + user.getUserId());
            return user.getUserId();
        }
        
        if (auth != null && auth.getPrincipal() != null) {
            System.out.println("Principal type: " + auth.getPrincipal().getClass().getName());
            System.out.println("Principal value: " + auth.getPrincipal().toString());
        }
        
        System.out.println("No valid user found, using fallback ID 1");
        return 1L;
    }

    public User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth != null && auth.getPrincipal() instanceof User) {
            return (User) auth.getPrincipal();
        }

        // Fallback: find user by ID
        Long userId = getCurrentUserId();
        return userRepository.findById(userId).orElse(null);
    }

}