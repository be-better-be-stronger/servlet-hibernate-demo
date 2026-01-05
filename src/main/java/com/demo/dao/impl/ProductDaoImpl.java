package com.demo.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.demo.config.HibernateUtil;
import com.demo.dao.ProductDao;
import com.demo.entity.Product;

public class ProductDaoImpl implements ProductDao {

	@Override
	public List<Product> findAllWithCategory(Session s) {
			String hql = """
					select p from Product p join fetch p.category order by p.id
					where p.active = true
					""";
			Query<Product> q = s.createQuery(hql, Product.class);
			return q.getResultList();
	
	}

	@Override
	public Product findByIdWithCategory(Session s, int id) {
			String hql = """
					select p from Product p join fetch p.category c 
					where p.active = true and p.id = :id 
					""";
			Query<Product> q = s.createQuery(hql, Product.class);
			q.setParameter("id", id);
			return q.uniqueResultOptional().orElse(null);
		
	}

	@Override
	public List<Product> findPage(int page, int pageSize, String q, Integer cat, String sort, String dir) {
		StringBuilder where = new StringBuilder(" WHERE p.active = true ");
		Map<String, Object> params = new HashMap<>();

		if (q != null && !q.isBlank()) {
			where.append(" AND LOWER(p.name) LIKE :kw ");
			params.put("kw", "%" + q.toLowerCase() + "%");
		}
		if (cat != null) {
			where.append(" AND p.category.id = :catId ");
			params.put("catId", cat);
		}

		// ---- sanitize dir
		String direction = "DESC";
		if ("asc".equalsIgnoreCase(dir))
			direction = "ASC";
		if ("desc".equalsIgnoreCase(dir))
			direction = "DESC";

		// ---- map sort -> field (whitelist)
		String sortField = "p.id"; // default
		if ("id".equalsIgnoreCase(sort)) {
			sortField = "p.id";
		} else if ("name".equalsIgnoreCase(sort)) {
			sortField = "p.name";
		} else if ("price".equalsIgnoreCase(sort)) {
			sortField = "p.price";
		} else if ("stock".equalsIgnoreCase(sort)) {
			sortField = "p.stock";
		} else if ("category".equalsIgnoreCase(sort)) {
			sortField = "c.name"; // 🔥 category sort theo tên category
		}

		String orderBy = " ORDER BY " + sortField + " " + direction + " ";

		// ✅ đặt alias c để order by c.name
		String hql = "SELECT p FROM Product p JOIN FETCH p.category c " + where + orderBy;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			var query = session.createQuery(hql, Product.class);
			for (var e : params.entrySet())
				query.setParameter(e.getKey(), e.getValue());

			query.setFirstResult((page - 1) * pageSize);
			query.setMaxResults(pageSize);
			return query.getResultList();
		}
	}

	@Override
	public long count(String q, Integer cat) {
		StringBuilder where = new StringBuilder(" WHERE 1=1 ");
		Map<String, Object> params = new HashMap<>();

		if (q != null && !q.isBlank()) {
			where.append(" AND LOWER(p.name) LIKE :kw ");
			params.put("kw", "%" + q.trim().toLowerCase() + "%");
		}
		if (cat != null) {
			where.append(" AND p.category.id = :catId ");
			params.put("catId", cat);
		}

		String hql = "SELECT COUNT(p.id) FROM Product p " + where;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			var query = session.createQuery(hql, Long.class);
			for (var e : params.entrySet())
				query.setParameter(e.getKey(), e.getValue());
			return query.getSingleResult();
		}
	}

	@Override
	public Product findById(Session session, int id) {
		return session.get(Product.class, id);
	}

	@Override
	public void update(Product p) {
		Transaction tx = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			tx = session.beginTransaction();
			session.merge(p);
			tx.commit();
		} catch (RuntimeException e) {
			if (tx != null)
				tx.rollback();
			throw e;
		}
	}

//	@Override
//	public boolean deactivateById(Session session, Integer id) {
//		int affected = session.createMutationQuery("""
//                update Product p
//                set p.active = false
//                where p.id = :id and p.active = true
//                """)
//                .setParameter("id", id)
//                .executeUpdate();
//
//        return affected > 0;
//	}

	@Override
	public void insert(Session s, Product p) {
		s.persist(p);
	}



}
