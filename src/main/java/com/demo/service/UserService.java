package com.demo.service;


import com.demo.entity.User;

public interface UserService {
	void register(String email, String password,
            String fullName, String phone, String address);

    User getUserDetail(Integer id); // fetch join profile
    void disableAccount(Integer userId);
}
