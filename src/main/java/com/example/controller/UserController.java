package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.model.User;
import com.example.service.UserService;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // Display the registration form
    @GetMapping("/user-register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User()); // empty user object for form binding
        return "register"; // maps to WEB-INF/views/register.jsp
    }

    // Handle form submission
    @PostMapping("/user-register")
    public String processRegisterForm(@ModelAttribute("user") User user, Model model) {
        // Save the user (using your service)
        userService.registerUser(user);

        // Add the saved user to the model for the summary page
        model.addAttribute("user", user);

        return "usersummary"; // maps to WEB-INF/views/usersummary.jsp
    }
}