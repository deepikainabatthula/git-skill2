package com.inventory.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class ProductDAO {

    // Save Product
    public void saveProduct(Product product) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.persist(product);

            tx.commit();

            System.out.println("Product saved successfully!");

        } catch (Exception e) {

            if (tx != null) {
                tx.rollback();
            }

            e.printStackTrace();
        }
    }

    // Get Product by ID
    public Product getProduct(int id) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.get(Product.class, id);

        }
    }

    // Update Product
    public void updateProduct(int id, double price, int quantity) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Product product = session.get(Product.class, id);

            if (product != null) {

                product.setPrice(price);
                product.setQuantity(quantity);

                session.merge(product);

                System.out.println("Product updated successfully!");
            } 
            else {
                System.out.println("Product not found!");
            }

            tx.commit();

        } catch (Exception e) {

            if (tx != null) {
                tx.rollback();
            }

            e.printStackTrace();
        }
    }

    // Delete Product
    public void deleteProduct(int id) {

        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            Product product = session.get(Product.class, id);

            if (product != null) {

                session.remove(product);

                System.out.println("Product deleted successfully!");
            } 
            else {
                System.out.println("Product not found!");
            }

            tx.commit();

        } catch (Exception e) {

            if (tx != null) {
                tx.rollback();
            }

            e.printStackTrace();
        }
    }
}