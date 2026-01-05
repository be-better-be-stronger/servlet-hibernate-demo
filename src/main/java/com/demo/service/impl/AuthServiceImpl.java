package com.demo.service.impl;

import com.demo.dao.UserDao;
import com.demo.dao.impl.UserDaoImpl;
import com.demo.dto.AuthUser;
import com.demo.entity.User;
import com.demo.persistence.TxTemplate;
import com.demo.security.PasswordEncoder;
import com.demo.service.AuthService;

public class AuthServiceImpl implements AuthService {
	private final UserDao userDao = new UserDaoImpl();
	@Override
	public AuthUser login(String email, String password) {
		return TxTemplate.execute(s -> {
			String e = (email == null) ? null : email.trim().toLowerCase();
		    if (e == null || e.isBlank() || password == null || password.isBlank()) return null;

		    User u = userDao.findByEmail(s, e);
		    
		    if (u == null) return null;

		    if (!"ACTIVE".equalsIgnoreCase(u.getStatus())) return null;

		    boolean ok = PasswordEncoder.matches(password, u.getPassword());
		    
		    if (!ok) return null;

		    return new AuthUser(u.getId(), u.getEmail(), u.getRole());
		});
	}

}
