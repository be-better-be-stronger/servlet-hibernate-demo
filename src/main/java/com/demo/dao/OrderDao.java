package com.demo.dao;

import java.util.List;

import org.hibernate.Session;

import com.demo.entity.Order;

/**
 * Data Access Object for {@link Order}.
 *
 * <p>This DAO is designed for Hibernate usage with OSIV disabled.
 * All methods assume that the {@link Session} lifecycle and transaction
 * boundary are managed at the Service layer.</p>
 */
public interface OrderDao {

    /**
     * Persists a new Order root entity.
     *
     * <p>This method assumes:
     * <ul>
     *   <li>The given {@code Order} is a transient root of an object graph.</li>
     *   <li>Any cascading to {@code OrderItem} is handled via entity mappings.</li>
     *   <li>The caller manages transaction commit/rollback.</li>
     * </ul>
     *
     * @param s      active Hibernate Session
     * @param order  transient Order entity
     * @return generated Order identifier
     */
    void save(Session s, Order order);

    /**
     * Loads Order detail for Order Detail use-case.
     *
     * <p>Fetched object graph:
     * <pre>
     * Order
     *  ├─ user
     *  └─ items
     *      └─ product
     * </pre>
     *
     * <p>Notes:
     * <ul>
     *   <li>Uses fetch joins to fully initialize required associations.</li>
     *   <li>Uses {@code distinct} internally to avoid duplicate Order results
     *       caused by collection fetch.</li>
     *   <li>Does NOT fetch deeper associations (e.g. Product.category)
     *       to prevent unnecessary graph expansion.</li>
     * </ul>
     *
     * <p>This method is safe to use with OSIV disabled.</p>
     *
     * @param s        active Hibernate Session
     * @param orderId  target Order identifier
     * @param userId   owner User identifier (data isolation)
     * @return fully initialized Order entity for detail view,
     *         or {@code null} if not found
     */
    Order findByIdWithItems(Session s, Integer userId, Integer orderId);

    /**
     * Loads Orders for Order List use-case (paged).
     *
     * <p>Fetched object graph:
     * <pre>
     * Order
     *  └─ user
     * </pre>
     *
     * <p>Notes:
     * <ul>
     *   <li>Does NOT fetch {@code items} collection to avoid
     *       pagination issues caused by collection fetch joins.</li>
     *   <li>Designed to be used together with {@link #countByUser(Session, Integer)}.</li>
     * </ul>
     *
     * @param s       active Hibernate Session
     * @param userId  owner User identifier
     * @param page    zero-based page index
     * @param size    page size
     * @return list of Orders for the requested page
     */
    List<Order> findByUser(Session s, Integer userId, int page, int size);

    /**
     * Counts Orders belonging to a specific user.
     *
     * <p>This method performs a lightweight count query and must NOT
     * include any fetch joins.</p>
     *
     * @param s       active Hibernate Session
     * @param userId  owner User identifier
     * @return total number of Orders for the given user
     */
    long countByUser(Session s, Integer userId);
}

