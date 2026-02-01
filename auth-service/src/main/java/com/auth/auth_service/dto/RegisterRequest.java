package com.auth.auth_service.dto;


import com.auth.auth_service.entity.Role;

public class RegisterRequest {
    private String username;
    private String password;
    private Role role; // STUDENT or TEACHER
    // getters/setters

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
