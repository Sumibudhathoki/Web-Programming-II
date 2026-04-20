package com.example.dao;

import com.example.dto.UserDTO;

<<<<<<< HEAD
import java.util.List;

/**
 * DAO (Data Access Object) Interface for User database operations.
 *
 * This interface defines WHAT database operations are available
 * (save, find, update, delete) but NOT HOW they are implemented.
 *
 * The actual implementation will be written in UserDAOImpl.
 *
 * Why use an interface?
 * - The Service layer depends on this interface instead of the implementation.
 * - If we switch from JDBC to JPA later, we only change the implementation.
 * - Makes unit testing easier using mock implementations.
 */
public interface UserDAO {

    // INSERT a new user into the database and return it with generated ID
    UserDTO save(UserDTO user);

    // SELECT all users from the database
    List<UserDTO> findAll();

    // SELECT one user by ID (returns null if not found)
    UserDTO findById(Long id);

    // UPDATE user information (returns null if user not found)
    UserDTO update(Long id, UserDTO user);

    // DELETE user by ID (returns true if deleted, false if not found)
    boolean delete(Long id);
}
=======
/**
 * Interface defining database operations for user accounts.
 * See AUTHENTICATION_DOCUMENTATION.md for full details.
 */
public interface UserDAO {

    UserDTO save(UserDTO user);

    UserDTO findByUsername(String username);
}
>>>>>>> 9af6a54 (Week5/6 Assignmney)
