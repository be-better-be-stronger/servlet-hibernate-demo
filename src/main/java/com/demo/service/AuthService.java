package com.demo.service;

import com.demo.dto.AuthUser;

public interface AuthService {
	AuthUser login(String email, String password);
}
