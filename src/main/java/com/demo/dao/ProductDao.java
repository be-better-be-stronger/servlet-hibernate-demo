package com.demo.dao;

import java.util.List;

import org.hibernate.Session;

import com.demo.entity.Product;

public interface ProductDao {
	List<Product> findAllWithCategory(Session s);
	Product  findByIdWithCategory(Session s, int id);
	    
    List<Product> findPage(int page, int pageSize, String q, Integer cat, String sort, String dir);
    long count(String q, Integer cat);
    
    Product findById(Session session, int id);
    void update(Product p);
//    boolean deactivateById(Session session, Integer id);
    void insert(Session s, Product p);

}
