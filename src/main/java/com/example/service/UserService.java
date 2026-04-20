package com.example.service;

<<<<<<< HEAD
import com.example.dao.UserDAO;
import com.example.dto.UserDTO;
import com.example.model.User;
=======
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

>>>>>>> 9af6a54 (Week5/6 Assignmney)
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

<<<<<<< HEAD
import java.util.ArrayList;
import java.util.List;

/**
 * Service layer for User operations.
 *
 * Responsibilities:
 * 1. Handle business logic
 * 2. Convert between User (model) and UserDTO (database object)
 * 3. Log important events
=======
import com.example.dao.UserDAO;
import com.example.dto.UserDTO;

/**
 * Handles user registration and authentication.
 * Passwords are hashed with SHA-256 before storage.
 * See AUTHENTICATION_DOCUMENTATION.md for full details.
>>>>>>> 9af6a54 (Week5/6 Assignmney)
 */
@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

<<<<<<< HEAD
    // DAO for database operations
    private final UserDAO userDAO;

    /**
     * Constructor injection (Spring provides the UserDAOImpl instance)
     */
=======
    private final UserDAO userDAO;

>>>>>>> 9af6a54 (Week5/6 Assignmney)
    public UserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    /**
<<<<<<< HEAD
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
=======
     * Register a new user. Returns true on success, false if username already exists.
     */
    public boolean registerUser(String username, String password, String email) {
        if (userDAO.findByUsername(username) != null) {
            logger.warn("Registration failed — username '{}' already exists", username);
            return false;
        }

        String hashedPassword = hashPassword(password);
        UserDTO user = new UserDTO(username, hashedPassword, email);
        userDAO.save(user);
        logger.info("User '{}' registered successfully", username);
        return true;
    }

    /**
     * Authenticate a user. Returns true if credentials are valid.
     */
    public boolean authenticate(String username, String password) {
        UserDTO user = userDAO.findByUsername(username);
        if (user == null) {
            logger.warn("Login failed — user '{}' not found", username);
            return false;
        }

        String hashedPassword = hashPassword(password);
        if (hashedPassword.equals(user.getPassword())) {
            logger.info("Login successful for user '{}'", username);
            return true;
        }

        logger.warn("Login failed — incorrect password for user '{}'", username);
        return false;
    }

    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not available", e);
        }
>>>>>>> 9af6a54 (Week5/6 Assignmney)
    }
}