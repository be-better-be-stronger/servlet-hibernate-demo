package com.demo.dao;

import java.util.List;

import org.hibernate.Session;

import com.demo.entity.Category;

public interface CategoryDao {
	List<Category> findAll(Session session);
    Category findById(Session session, Integer id);
    
 // “lộ ORM”: fetch join để lấy category kèm products 1 phát
    Category findByIdWithProducts(Session session, Integer id);

    void create(Session session, Category c);
    void delete(Session session, Category c);

    boolean existsByName(Session session, String name);
    boolean hasProducts(Session session, Integer categoryId); // để phục vụ delete strategy ON DELETE NO ACTION
}
