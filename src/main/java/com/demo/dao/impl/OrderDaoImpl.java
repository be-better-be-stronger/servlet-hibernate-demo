package com.demo.dao.impl;

import java.util.List;

import org.hibernate.Session;

import com.demo.dao.OrderDao;
import com.demo.entity.Order;

public class OrderDaoImpl implements OrderDao{

	@Override
	public void save(Session s, Order order) {
		s.persist(order);
	}

	@Override
	public Order findByIdWithItems(Session s, Integer userId, Integer orderId) {
		String hql = """
	            select distinct o
	            from Order o
	            left join fetch o.items i
	            left join fetch i.product p
	            where o.id = :oid and o.user.id = :uid
	        """;
	        return s.createQuery(hql, Order.class)
	                .setParameter("oid", orderId)
	                .setParameter("uid", userId)
	                .uniqueResult();
	}

	@Override
	public List<Order> findByUser(Session s, Integer userId, int page, int size) {
		String hql = """
	            select o
	            from Order o
	            where o.user.id = :uid
	            order by o.id desc
	        """;
	        return s.createQuery(hql, Order.class)
	                .setParameter("uid", userId)
	                .setFirstResult((page - 1) * size)
	                .setMaxResults(size)
	                .list();
	}

	@Override
	public long countByUser(Session s, Integer userId) {
		String hql = "select count(o.id) from Order o where o.user.id = :uid";
        Long n = s.createQuery(hql, Long.class)
                  .setParameter("uid", userId)
                  .uniqueResult();
        return n == null ? 0L : n;
	}

	

}
