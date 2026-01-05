package com.demo.dao;

import org.hibernate.Session;

import com.demo.entity.User;

public interface UserDao {
    User findById(Session session, Integer id);
    User findByEmail(Session s, String email);
    User findByIdWithProfile(Session session, Integer id);

    void create(Session session, User u); 
}

