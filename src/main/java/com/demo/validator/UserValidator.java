package com.demo.validator;

import com.demo.entity.User;
import com.demo.exception.BadRequestException;
import com.demo.exception.NotFoundException;

public final class UserValidator {
    private UserValidator() {}

    public static Integer requireUserId(Integer userId) {
        if (userId == null)
            throw new BadRequestException("userId is required");
        return userId;
    }
    
    public static User requireFound(User u) {
        if (u == null)
            throw new NotFoundException("User not found");
        return u;
    }
}

