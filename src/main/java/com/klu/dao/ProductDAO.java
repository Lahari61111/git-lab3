package com.klu.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.klu.entity.Product;
import com.klu.util.HibernateUtil;

public class ProductDAO {

    // =========================
    // CREATE
    // =========================
    public void saveProduct(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(product);
        tx.commit();
        session.close();
    }

    // =========================
    // READ
    // =========================
    public Product getProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Product product = session.get(Product.class, id);
        session.close();
        return product;
    }

    // =========================
    // UPDATE
    // =========================
    public void updateProduct(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.update(product);
        tx.commit();
        session.close();
    }

    // =========================
    // DELETE
    // =========================
    public void deleteProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Product product = session.get(Product.class, id);
        if (product != null) {
            session.delete(product);
        }
        tx.commit();
        session.close();
    }

    // =====================================================
    // HQL - SORTING
    // =====================================================

    public void sortByPriceAsc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery(
                "FROM Product p ORDER BY p.price ASC", Product.class);

        query.list().forEach(System.out::println);
        session.close();
    }

    public void sortByPriceDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery(
                "FROM Product p ORDER BY p.price DESC", Product.class);

        query.list().forEach(System.out::println);
        session.close();
    }

    public void sortByQuantityDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery(
                "FROM Product p ORDER BY p.quantity DESC", Product.class);

        query.list().forEach(System.out::println);
        session.close();
    }

    // =====================================================
    // HQL - PAGINATION
    // =====================================================

    public void firstThreeProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery("FROM Product", Product.class);
        query.setFirstResult(0);
        query.setMaxResults(3);

        query.list().forEach(System.out::println);
        session.close();
    }

    public void nextThreeProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery("FROM Product", Product.class);
        query.setFirstResult(3);
        query.setMaxResults(3);

        query.list().forEach(System.out::println);
        session.close();
    }

    // =====================================================
    // HQL - AGGREGATE FUNCTIONS
    // =====================================================

    public void countTotalProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Long count = session.createQuery(
                "SELECT COUNT(p) FROM Product p", Long.class)
                .uniqueResult();

        System.out.println("Total Products: " + count);
        session.close();
    }

    public void countProductsWithStock() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Long count = session.createQuery(
                "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0",
                Long.class).uniqueResult();

        System.out.println("Products with quantity > 0: " + count);
        session.close();
    }

    public void countGroupedByDescription() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Object[]> query = session.createQuery(
                "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description",
                Object[].class);

        List<Object[]> results = query.list();

        for (Object[] row : results) {
            System.out.println("Description: " + row[0] +
                    " | Count: " + row[1]);
        }

        session.close();
    }

    public void findMinMaxPrice() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Object[] result = session.createQuery(
                "SELECT MIN(p.price), MAX(p.price) FROM Product p",
                Object[].class).uniqueResult();

        System.out.println("Minimum Price: " + result[0]);
        System.out.println("Maximum Price: " + result[1]);

        session.close();
    }

    // =====================================================
    // HQL - WHERE (Price Range)
    // =====================================================

    public void productsInPriceRange(double min, double max) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery(
                "FROM Product p WHERE p.price BETWEEN :min AND :max",
                Product.class);

        query.setParameter("min", min);
        query.setParameter("max", max);

        query.list().forEach(System.out::println);
        session.close();
    }

    // =====================================================
    // HQL - LIKE OPERATIONS
    // =====================================================

    public void nameStartsWith(String prefix) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery(
                "FROM Product p WHERE p.name LIKE :prefix",
                Product.class);

        query.setParameter("prefix", prefix + "%");
        query.list().forEach(System.out::println);
        session.close();
    }

    public void nameEndsWith(String suffix) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery(
                "FROM Product p WHERE p.name LIKE :suffix",
                Product.class);

        query.setParameter("suffix", "%" + suffix);
        query.list().forEach(System.out::println);
        session.close();
    }

    public void nameContains(String keyword) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery(
                "FROM Product p WHERE p.name LIKE :keyword",
                Product.class);

        query.setParameter("keyword", "%" + keyword + "%");
        query.list().forEach(System.out::println);
        session.close();
    }

    public void nameWithExactLength(int length) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery(
                "FROM Product p WHERE LENGTH(p.name) = :len",
                Product.class);

        query.setParameter("len", length);
        query.list().forEach(System.out::println);
        session.close();
    }
}