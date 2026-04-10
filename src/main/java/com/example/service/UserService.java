package com.example.service;

import com.example.dao.UserDAO;
import com.example.dto.UserDTO;
import com.example.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service layer for User operations.
 *
 * Responsibilities:
 * 1. Handle business logic
 * 2. Convert between User (model) and UserDTO (database object)
 * 3. Log important events
 */
@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    // DAO for database operations
    private final UserDAO userDAO;

    /**
     * Constructor injection (Spring provides the UserDAOImpl instance)
     */
    public UserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    /**
     * Register a new user.
     */
    public User registerUser(String name, String email, String password) {

        logger.info("Registering new user: name={}, email={}", name, email);

        UserDTO dto = new UserDTO(name, email, password);

        UserDTO saved = userDAO.save(dto);

        logger.info("User registered successfully with id: {}", saved.getId());

        return toUser(saved);
    }

    /**
     * Get all users.
     */
    public List<User> getAllUsers() {

        List<UserDTO> dtos = userDAO.findAll();

        logger.info("Retrieved {} users from database", dtos.size());

        List<User> users = new ArrayList<>();

        for (UserDTO dto : dtos) {
            users.add(toUser(dto));
        }

        return users;
    }

    /**
     * Get user by ID
     */
    public User getUserById(Long id) {

        UserDTO dto = userDAO.findById(id);

        if (dto == null) {

            logger.info("User not found with id: {}", id);

            return null;
        }

        return toUser(dto);
    }

    /**
     * Update user
     */
    public User updateUser(Long id, User updated) {

        UserDTO dto = new UserDTO(
                updated.getName(),
                updated.getEmail(),
                updated.getPassword()
        );

        UserDTO result = userDAO.update(id, dto);

        if (result == null) {

            logger.info("Cannot update - user not found with id: {}", id);

            return null;
        }

        return toUser(result);
    }

    /**
     * Delete user
     */
    public boolean deleteUser(Long id) {

        boolean deleted = userDAO.delete(id);

        if (!deleted) {
            logger.info("Cannot delete - user not found with id: {}", id);
        }

        return deleted;
    }

    /**
     * Convert DTO to Model
     */
    private User toUser(UserDTO dto) {

        User user = new User(
                dto.getName(),
                dto.getEmail(),
                dto.getPassword()
        );

        user.setId(dto.getId());

        return user;
    }
}