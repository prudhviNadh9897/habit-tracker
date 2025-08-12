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

@Controller
public class EmailAuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/email-login")
    public String emailLogin(@RequestParam String email, @RequestParam String name, HttpServletRequest request) {
        User user = userService.createOrGetUser(email, name, "email");
        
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