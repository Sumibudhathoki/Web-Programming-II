package com.example.service;

import com.example.model.User;
import org.springframework.stereotype.Service;

@Service // Let Spring manage this bean
public class UserService {

    public void registerUser(User user) {
        System.out.println("User Registered Successfully");
        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Password: " + user.getPassword());
    }
}