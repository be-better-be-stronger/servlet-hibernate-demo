package com.demo.dao.impl;

import java.util.List;

import org.hibernate.Session;
import com.demo.dao.CategoryDao;
import com.demo.entity.Category;

public class CategoryDaoImpl implements CategoryDao {

	@Override
	public List<Category> findAll(Session session) {
			return session
					.createQuery("""							
							SELECT c FROM Category c ORDER BY c.name
							""", Category.class)
					.getResultList();
	}

	@Override
	public Category findById(Session session, Integer id) {
			return session.get(Category.class, id);
	}

	@Override
	public Category findByIdWithProducts(Session session, Integer id) {
			return session.createQuery("""
					select distinct c 
					from Category c 
					left join fetch c.products p 
					where c.id = :id
					""", Category.class)
					.setParameter("id", id)
					.uniqueResult();
		
	}

	@Override
	public void create(Session session, Category c) {
		session.persist(c);
	}

	@Override
	public void delete(Session session, Category c) {
		session.remove(c);
	}

	@Override
	public boolean existsByName(Session session, String name) {
		Long count = session.createQuery("select count(c.id) from Category c where lower(c.name) = :name", Long.class)
				.setParameter("name", name.toLowerCase()).uniqueResult();
		return count != null && count > 0;
	}

	@Override
	public boolean hasProducts(Session session, Integer categoryId) {
		Long cnt = session.createQuery("select count(p.id) from Product p where p.category.id = :cid", Long.class)
				.setParameter("cid", categoryId).uniqueResult();
		return cnt != null && cnt > 0;
	}

}
