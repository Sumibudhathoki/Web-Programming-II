package com.example.dao;

<<<<<<< HEAD
import com.example.dto.UserDTO;
=======
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

>>>>>>> 9af6a54 (Week5/6 Assignmney)
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

<<<<<<< HEAD
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

/**
 * DAO implementation for User database operations.
 * Uses Spring JdbcTemplate to interact with the database.
 */
=======
import com.example.dto.UserDTO;

>>>>>>> 9af6a54 (Week5/6 Assignmney)
@Repository
public class UserDAOImpl implements UserDAO {

    private static final Logger logger = LoggerFactory.getLogger(UserDAOImpl.class);

    private final JdbcTemplate jdbcTemplate;

<<<<<<< HEAD
    /**
     * RowMapper: converts a database row into a UserDTO object
     */
    private final RowMapper<UserDTO> rowMapper = (rs, rowNum) -> new UserDTO(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("password")
    );

    /**
     * Constructor
     */
=======
    // Convert database row into UserDTO object
    private final RowMapper<UserDTO> rowMapper = (rs, rowNum) -> new UserDTO(
            rs.getLong("id"),
            rs.getString("username"),
            rs.getString("password"),
            rs.getString("email")
    );

>>>>>>> 9af6a54 (Week5/6 Assignmney)
    public UserDAOImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        initTable();
    }

<<<<<<< HEAD
    /**
     * Creates users table if it does not exist
     */
    private void initTable() {
        try {
            jdbcTemplate.execute(
                    "CREATE TABLE IF NOT EXISTS users (" +
                            "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                            "name VARCHAR(255) NOT NULL, " +
                            "email VARCHAR(255) NOT NULL, " +
                            "password VARCHAR(255) NOT NULL" +
                            ")"
            );

            logger.info("User table initialized successfully");

        } catch (Exception e) {
            logger.error("Failed to initialize users table: {}", e.getMessage(), e);
=======
    // Create fresh table (removes old FULL_NAME error)
    private void initTable() {
        try {
            // Delete old table if exists
            jdbcTemplate.execute("DROP TABLE IF EXISTS users");

            // Create new clean table
            jdbcTemplate.execute(
                    "CREATE TABLE users (" +
                            "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                            "username VARCHAR(255) NOT NULL UNIQUE, " +
                            "password VARCHAR(255) NOT NULL, " +
                            "email VARCHAR(255) NOT NULL" +
                            ")"
            );

            logger.info("Users table created successfully.");

        } catch (Exception e) {
            logger.error("Error creating users table: {}", e.getMessage(), e);
>>>>>>> 9af6a54 (Week5/6 Assignmney)
            throw e;
        }
    }

<<<<<<< HEAD
    /**
     * INSERT new user
     */
    @Override
    public UserDTO save(UserDTO user) {

        String sql = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";

        try {

=======
    // Save new user
    @Override
    public UserDTO save(UserDTO user) {

        String sql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";

        try {
>>>>>>> 9af6a54 (Week5/6 Assignmney)
            KeyHolder keyHolder = new GeneratedKeyHolder();

            jdbcTemplate.update(connection -> {
                PreparedStatement ps =
                        connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

<<<<<<< HEAD
                ps.setString(1, user.getName());
                ps.setString(2, user.getEmail());
                ps.setString(3, user.getPassword());

                return ps;

            }, keyHolder);

            Long generatedId = keyHolder.getKey().longValue();

            user.setId(generatedId);

            logger.info("User inserted successfully with id: {}", generatedId);

            return user;

        } catch (Exception e) {
            logger.error("Database error while saving user: {}", e.getMessage(), e);
            throw e;
        }
    }

    /**
     * SELECT all users
     */
    @Override
    public List<UserDTO> findAll() {
        try {
            return jdbcTemplate.query("SELECT * FROM users", rowMapper);

        } catch (Exception e) {
            logger.error("Database error while fetching users: {}", e.getMessage(), e);
            throw e;
        }
    }

    /**
     * SELECT user by ID
     */
    @Override
    public UserDTO findById(Long id) {

        try {

            List<UserDTO> results = jdbcTemplate.query(
                    "SELECT * FROM users WHERE id = ?",
                    rowMapper,
                    id
            );

            if (results.isEmpty()) {
                return null;
            }

            return results.get(0);

        } catch (Exception e) {
            logger.error("Database error while fetching user with id {}: {}", id, e.getMessage(), e);
            throw e;
        }
    }

    /**
     * UPDATE user
     */
    @Override
    public UserDTO update(Long id, UserDTO user) {

        try {

            int rowsChanged = jdbcTemplate.update(
                    "UPDATE users SET name = ?, email = ?, password = ? WHERE id = ?",
                    user.getName(),
                    user.getEmail(),
                    user.getPassword(),
                    id
            );

            if (rowsChanged == 0) {
                return null;
            }

            user.setId(id);

            logger.info("User updated successfully with id: {}", id);
=======
                ps.setString(1, user.getUsername());
                ps.setString(2, user.getPassword());
                ps.setString(3, user.getEmail());

                return ps;
            }, keyHolder);

            Long id = keyHolder.getKey().longValue();
            user.setId(id);

            logger.info("User saved successfully with ID {}", id);
>>>>>>> 9af6a54 (Week5/6 Assignmney)

            return user;

        } catch (Exception e) {
<<<<<<< HEAD
            logger.error("Database error while updating user with id {}: {}", id, e.getMessage(), e);
=======
            logger.error("Error saving user: {}", e.getMessage(), e);
>>>>>>> 9af6a54 (Week5/6 Assignmney)
            throw e;
        }
    }

<<<<<<< HEAD
    /**
     * DELETE user
     */
    @Override
    public boolean delete(Long id) {

        try {

            int rowsDeleted = jdbcTemplate.update(
                    "DELETE FROM users WHERE id = ?",
                    id
            );

            if (rowsDeleted > 0) {
                logger.info("User deleted successfully with id: {}", id);
                return true;
            }

            return false;

        } catch (Exception e) {
            logger.error("Database error while deleting user with id {}: {}", id, e.getMessage(), e);
=======
    // Find user by username
    @Override
    public UserDTO findByUsername(String username) {

        try {
            List<UserDTO> users = jdbcTemplate.query(
                    "SELECT * FROM users WHERE username = ?",
                    rowMapper,
                    username
            );

            if (users.isEmpty()) {
                return null;
            }

            return users.get(0);

        } catch (Exception e) {
            logger.error("Error finding user: {}", e.getMessage(), e);
>>>>>>> 9af6a54 (Week5/6 Assignmney)
            throw e;
        }
    }
}