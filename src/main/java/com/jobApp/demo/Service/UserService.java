package com.jobApp.demo.Service;

import com.jobApp.demo.Model.User;
import com.jobApp.demo.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // 1. The "authenticate" method for your new REST login
    public boolean authenticate(String username, String password) {
        // Look up the user by username
        User user = repo.findByUsername(username);

        // Check if user exists and password matches
        if (user != null && user.getPassword().equals(password)) {
            return true;
        }
        return false;
    }

    // 2. To save new users during Registration (REST version)
    public void saveUser(User user) {
        repo.save(user);
    }

    // 3. Get all users for the SMS broadcast logic in JobController
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // --- You can keep your old methods below for compatibility ---

    public void registerUser(User user) {
        repo.save(user);
    }

    public User loginCheck(String email, String password) {
        User user = repo.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}