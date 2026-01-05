package com.demo.dao;

import org.hibernate.Session;

import com.demo.entity.Cart;

public interface CartDao {
    Cart findByUserId(Session session, int userId);
    Cart findByUserIdWithItems(Session session, int userId);
    void save(Session s, Cart cart);
    void delete(Session session, Cart cart);
}
