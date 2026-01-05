package com.demo.dao.impl;

import org.hibernate.Session;

import com.demo.dao.CartDao;
import com.demo.entity.Cart;


public class CartDaoImpl implements CartDao{
	@Override
	public Cart findByUserId(Session session, int userId) {
        return session.createQuery("""
                select c
                from Cart c
                where c.user.id = :uid
                """, Cart.class)
                .setParameter("uid", userId)
                .uniqueResult();
	}

	@Override
	public Cart findByUserIdWithItems(Session session, int userId) {
        return session.createQuery("""
                select distinct c
                from Cart c
                left join fetch c.items i
                left join fetch i.product
                where c.user.id = :uid
                """, Cart.class)
                .setParameter("uid", userId)
                .uniqueResult();
	}

	@Override
	public void save(Session s, Cart cart) {
		s.persist(cart);		
	}

	@Override
	public void delete(Session session, Cart cart) {
        session.remove(cart);		
	}

}
