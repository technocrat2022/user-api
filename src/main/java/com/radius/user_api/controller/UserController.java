package com.radius.user_api.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    // Simple in-memory storage (for now, no database)
    private static Map<Long, User> userStore = new HashMap<>();
    private static Long idCounter = 1L;
    
    // GET all users
    @GetMapping
    public List<User> getAllUsers() {
        return new ArrayList<>(userStore.values());
    }
    
    // GET user by ID
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userStore.getOrDefault(id, null);
    }
    
    // CREATE user
    @PostMapping
    public User createUser(@RequestBody User user) {
        user.setId(idCounter++);
        userStore.put(user.getId(), user);
        return user;
    }
    
    // UPDATE user
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        userStore.put(id, user);
        return user;
    }
    
    // DELETE user
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userStore.remove(id);
    }
}

// Simple User class
class User {
    private Long id;
    private String name;
    private String email;
    
    public User() {}
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }
    
    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}