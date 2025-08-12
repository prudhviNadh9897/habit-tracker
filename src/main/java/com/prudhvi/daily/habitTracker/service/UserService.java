package com.prudhvi.daily.habitTracker.service;

import com.prudhvi.daily.habitTracker.models.User;
import com.prudhvi.daily.habitTracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HabitService habitService;

    public User createOrGetUser(String email, String name, String provider) {
        return userRepository.findByUserEmail(email)
                .orElseGet(() -> {
                    User newUser = new User(null, name, email, provider);
                    User savedUser = userRepository.save(newUser);
                    habitService.createDefaultHabits(savedUser.getUserId());
                    return savedUser;
                });
    }
}
