package com.example.dto;

/**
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
 */
public class UserDTO {

    private Long id;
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