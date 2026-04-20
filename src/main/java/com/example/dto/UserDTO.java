package com.example.dto;

/**
<<<<<<< HEAD
 * DTO (Data Transfer Object) — a simple container for passing user data
 * between the Service layer and the DAO (database) layer.
 *
 * Why not just use the User model everywhere?
 * The User model may contain validation annotations (@NotBlank, @Email, etc.)
 * used only in the Controller layer. The database layer does not need validation —
 * it only stores and retrieves raw data. The DTO keeps these responsibilities separate.
 *
 * Think of it like this:
 * - User = what the user interacts with (includes validation)
 * - UserDTO = what the database layer uses (plain data)
=======
 * Data Transfer Object for user accounts.
 * Used by the DAO layer to store/retrieve user data from the database.
 * See AUTHENTICATION_DOCUMENTATION.md for full details.
>>>>>>> 9af6a54 (Week5/6 Assignmney)
 */
public class UserDTO {

    private Long id;
<<<<<<< HEAD
    private String name;
    private String email;
    private String password;

    // No-argument constructor
    public UserDTO() {
    }

    // Constructor without id (used when creating a NEW user)
    public UserDTO(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Constructor with id (used when retrieving user from database)
    public UserDTO(Long id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "UserDTO{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}
=======
    private String username;
    private String password; // stored as SHA-256 hash
    private String email;

    public UserDTO() {}

    public UserDTO(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public UserDTO(Long id, String username, String password, String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
>>>>>>> 9af6a54 (Week5/6 Assignmney)
