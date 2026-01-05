package com.demo.dao.impl;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.demo.config.HibernateUtil;
import com.demo.dao.UserDao;
import com.demo.entity.User;

public class UserDaoImpl implements UserDao {

    @Override
    public User findById(Session session, Integer id) {
    	return session.get(User.class, id);
    }

    @Override
    public User findByEmail(Session session, String email) {
    	return session.createQuery("select u from User u where lower(u.email)=:e", User.class)
                .setParameter("e", email.trim().toLowerCase())
                .uniqueResultOptional().orElse(null);
    }

    @Override
    public User findByIdWithProfile(Session session, Integer id) {
            // fetch join để JSP không chết LAZY
            return session.createQuery(
                    "select u from User u left join fetch u.profile where u.id = :id",
                    User.class
            ).setParameter("id", id)
             .uniqueResultOptional().orElse(null);        
    }

    @Override
    public void create(Session s, User u) { s.persist(u); }



    

   
}
