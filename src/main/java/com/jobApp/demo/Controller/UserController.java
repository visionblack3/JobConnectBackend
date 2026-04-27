package com.jobApp.demo.Controller;

import com.jobApp.demo.Model.User;
import com.jobApp.demo.Service.NotificationTemplates;
import com.jobApp.demo.Service.SmsService;
import com.jobApp.demo.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController // CHANGED: Returns JSON data, not HTML views
@RequestMapping("/api") // Universal prefix
@CrossOrigin(origins = "*") // Allows your Netlify frontend to connect
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private SmsService smsService;

    // NOTE: We DELETED showLoginPage() and showRegistrationPage()
    // because those .html files are now hosted on Netlify/Vercel.

    // Process Registration
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        // @RequestBody is critical for reading JSON from your script.js
        try {
            userService.saveUser(user); // Save to MySQL

            // Attempt to send Welcome SMS
            if (user.getPhoneNumber() != null && !user.getPhoneNumber().isEmpty()) {
                String welcomeMsg = NotificationTemplates.registrationWelcome(user.getUsername());
                smsService.send(user.getPhoneNumber(), welcomeMsg);
            }

            return ResponseEntity.ok(Map.of("message", "Registration successful"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Registration failed: " + e.getMessage());
        }
    }

    // Process Login (Basic Implementation)
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        // Add your login logic/authentication check here
        boolean isAuthenticated = userService.authenticate(username, password);

        if (isAuthenticated) {
            return ResponseEntity.ok(Map.of("message", "Login successful"));
        } else {
            return ResponseEntity.status(401).body("Invalid username or password");
        }
    }
}