package com.bcs.booking2025.models;

/**
 * A user binds together an email, password and role in the usage of the Booking API (2025 Edition).
 * <p>This object is abstract as its inheritors represent different roles and permissions necessary for the proper use
 * of the API.</p>
 */
public abstract class User {

    private String email;
    private String password;

    private UserRole role;

    protected User(UserRole role) {
        this.role = role;
    }

    protected User(String email, String password, UserRole role) {
        this.email = email;
        this.password = password;
        this.role = role;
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

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}
