package com.demo.lab;

import java.math.BigDecimal;

import org.hibernate.*;

import com.demo.config.HibernateUtil;
import com.demo.entity.Category;
import com.demo.entity.Product;

public class HibernateCoreLab {
	public static void main(String[] args) {
        SessionFactory sf = HibernateUtil.getSessionFactory();

//        case1_transient_to_persistent(sf);
//        case2_dirty_checking(sf);
//        case3_detached_no_update(sf);
        case4_detached_merge(sf);

        HibernateUtil.shutdown();
    }

    // Case 1: Transient -> Persistent (persist => INSERT)
    private static void case1_transient_to_persistent(SessionFactory sf) {
        System.out.println("\n=== CASE 1: transient -> persistent (persist => INSERT) ===");
        try (Session s = sf.openSession()) {
            Transaction tx = s.beginTransaction();

            
            Product p = new Product();           // transient
            
            p.setName("LAB Product");
            p.setStock(100);
            p.setPrice(new BigDecimal("99.99"));
            
            Category c = s.get(Category.class, 1);
            p.setCategory(c);

            s.persist(p);                        // now persistent/managed
            // Note: INSERT có thể xảy ra ngay hoặc lúc flush/commit tuỳ config/ID strategy

            tx.commit();
            
//            var stats = sf.getStatistics();
//            System.out.println(stats);

            System.out.println("Inserted product id = " + p.getId());
            System.out.println("Category: " + p.getCategory().getName());
        }
    }

    // Case 2: Managed dirty checking (set field => UPDATE khi commit)
    private static void case2_dirty_checking(SessionFactory sf) {
        System.out.println("\n=== CASE 2: managed dirty checking (set field => UPDATE on commit) ===");
        try (Session s = sf.openSession()) {
            Transaction tx = s.beginTransaction();

            Product p = s.get(Product.class, 1); // managed
            System.out.println("Product " + p.getName() + " is managed by hibernate: " + s.contains(p));
            System.out.println("Loaded name = " + p.getName());

            p.setName("Product A"); // chỉ set field, không gọi update()

            tx.commit(); // flush => UPDATE
        }
    }

    // Case 3: Detached sửa field KHÔNG update (vì session đã đóng)
    private static void case3_detached_no_update(SessionFactory sf) {
        System.out.println("\n=== CASE 3: detached change DOES NOT persist (no UPDATE) ===");

        Product detached;
        try (Session s1 = sf.openSession()) {
            Transaction tx1 = s1.beginTransaction();
            detached = s1.get(Product.class, 1); // managed trong s1
            tx1.commit(); // commit xong vẫn managed đến khi close
        } // s1 close => detached

        // detached object: sửa field ở đây Hibernate KHÔNG biết
        System.out.println("product name: " + detached.getName());
        detached.setName(detached.getName() + " [detached-change]");

        // Mở session mới rồi commit mà không merge/attach => không UPDATE
        try (Session s2 = sf.openSession()) {
            Transaction tx2 = s2.beginTransaction();
            // Không làm gì với detached (không merge, không update)
            tx2.commit();
        }

        System.out.println("Detached changed, but no merge => DB should NOT change.");
    }

    // Case 4: Detached -> merge (UPDATE)
    private static void case4_detached_merge(SessionFactory sf) {
        System.out.println("\n=== CASE 4: detached -> merge (UPDATE) ===");

        Product detached;
        try (Session s1 = sf.openSession()) {
            Transaction tx1 = s1.beginTransaction();
            detached = s1.get(Product.class, 1);
            tx1.commit();
        } // detached

        detached.setName(detached.getName() + " [merge]");

        try (Session s2 = sf.openSession()) {
            Transaction tx2 = s2.beginTransaction();

            Product managed = (Product) s2.merge(detached);
            // QUAN TRỌNG: managed mới là instance được quản lý trong s2
            // detached vẫn detached

            tx2.commit(); // flush => UPDATE
            System.out.println("managed == detached ? " + (managed == detached)); // thường là false
        }
    }
}
