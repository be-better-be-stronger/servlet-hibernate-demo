package com.demo.service.impl;

import java.time.LocalDateTime;
import java.util.Locale;


import com.demo.dao.UserDao;
import com.demo.dao.impl.UserDaoImpl;
import com.demo.entity.User;
import com.demo.entity.UserProfile;
import com.demo.entity.UserRole;
import com.demo.entity.UserStatus;
import com.demo.exception.BadRequestException;
import com.demo.exception.ConflictException;
import com.demo.exception.NotFoundException;
import com.demo.persistence.TxTemplate;
import com.demo.security.PasswordEncoder;
import com.demo.service.UserService;
import com.demo.validator.UserValidator;

public class UserServiceImpl implements UserService {
	
    private final UserDao userDao = new UserDaoImpl();
    
    @Override
    public User getUserDetail(Integer id) {
        return  TxTemplate.execute(s -> {
        	if (id == null) throw new BadRequestException("id is required");
            return userDao.findByIdWithProfile(s, id);
        });
    }

	@Override
	public void disableAccount(Integer userId) {
		Integer uId = UserValidator.requireUserId(userId);
		TxTemplate.execute(s -> {
	        // phải fetch join profile để thao tác orphanRemoval chắc chắn
	        User u = UserValidator.requireFound(userDao.findByIdWithProfile(s, uId));
	        // soft delete
	        u.setStatus("DISABLED");
	        u.setDisabledAt(LocalDateTime.now());	    
	        u.setProfile(null); // 🔥 ORM lộ: orphanRemoval=true => profile bị DELETE khi commit

			return null;
		});
		
	}

	@Override
	public void register(String email, String password, String fullName, String phone, String address) {
		
		TxTemplate.execute(s -> {
			
	        if (email == null || email.isBlank()) throw new BadRequestException("Email is required");
	        if (password == null || password.isBlank()) throw new BadRequestException("Password is required");
	        if (fullName == null || fullName.isBlank()) throw new BadRequestException("Full name is required");

	        String e = email.trim().toLowerCase(Locale.ROOT);
	        if (userDao.findByEmail(s, e) != null) 
	        	throw new ConflictException("Email already exists");
	        
	        String hashedPassword = PasswordEncoder.hash(password.trim());

	        User u = new User();
	        u.setEmail(e);
	        u.setPassword(hashedPassword);      
	        u.setRole(UserRole.USER.name());
	        u.setStatus(UserStatus.ACTIVE.name());
	        u.setDisabledAt(null);

	        UserProfile p = new UserProfile();
	        p.setFullName(fullName.trim());
	        p.setPhone(phone == null ? null : phone.trim());
	        p.setAddress(address == null ? null : address.trim());

	        // 🔥 rất quan trọng: đồng bộ 2 chiều (owning side là profile.user)
	        u.setProfile(p);

	        // 🔥 ORM lộ: persist user => persist profile (cascade + @MapsId)
	        userDao.create(s, u);
	        
	        return null;
		});
		
	}


}

