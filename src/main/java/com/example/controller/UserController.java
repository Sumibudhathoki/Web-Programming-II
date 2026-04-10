package com.example.controller;

import com.example.model.User;
import com.example.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // JSP view
    @GetMapping("/user/register")
    public String showForm() { return "userForm"; }

    @PostMapping("/user/register")
    public String registerForm(@RequestParam String name,
                               @RequestParam String email,
                               @RequestParam String password,
                               Model model) {
        User user = userService.registerUser(name, email, password);
        model.addAttribute("user", user);
        return "userSummary";
    }

    // REST API
    @PostMapping("/api/users")
    @ResponseBody
    public ResponseEntity<?> createUser(@Valid @RequestBody User user) {
        User saved = userService.registerUser(user.getName(), user.getEmail(), user.getPassword());
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("user", saved);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/users")
    @ResponseBody
    public ResponseEntity<?> getAllUsers() {
        List<User> users = userService.getAllUsers();
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("count", users.size());
        response.put("users", users);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/users/{id}")
    @ResponseBody
    public ResponseEntity<?> getUser(@PathVariable("id") Long id) {
        User user = userService.getUserById(id);
        if (user == null) return ResponseEntity.status(404).body(Map.of("status","error","message","User not found"));
        return ResponseEntity.ok(Map.of("status","success","user", user));
    }


    @PutMapping("/api/users/{id}")
    @ResponseBody
    public ResponseEntity<?> updateUser(@PathVariable("id") Long id, @Valid @RequestBody User user) {
        User updated = userService.updateUser(id, user);
        if (updated == null) return ResponseEntity.status(404).body(Map.of("status","error","message","User not found"));
        return ResponseEntity.ok(Map.of("status","success","user", updated));
    }

    @DeleteMapping("/api/users/{id}")
    @ResponseBody
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        boolean deleted = userService.deleteUser(id);
        if (!deleted) return ResponseEntity.status(404).body(Map.of("status","error","message","User not found"));
        return ResponseEntity.ok(Map.of("status","success","message","User deleted"));
    }
}