package com.demo.dto;

import java.io.Serializable;

import com.demo.entity.UserRole;

public class AuthUser implements Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final Integer id;
    private final String email;
    private final String role;

    public AuthUser(Integer id, String email, String role) {
        this.id = id;
        this.email = email;
        this.role = role;
    }
    public Integer getId() { return id; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    
    public boolean isAdmin() {
    	return UserRole.ADMIN.name().equals(role);
    }
}
