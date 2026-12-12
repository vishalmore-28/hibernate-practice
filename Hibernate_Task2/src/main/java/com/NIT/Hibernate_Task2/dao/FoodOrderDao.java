package com.NIT.Hibernate_Task2.dao;

import com.NIT.Hibernate_Task2.entity.FoodOrder;
import com.NIT.Hibernate_Task2.validation.BeanValidator;
import java.util.Objects;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

/**
 * DAO encapsulating transactional Hibernate CRUD operations for FoodOrder.
 */
public class FoodOrderDao {

    private final SessionFactory sessionFactory;

    public FoodOrderDao(SessionFactory sessionFactory) {
        this.sessionFactory = Objects.requireNonNull(sessionFactory, "sessionFactory must not be null");
    }

    public void save(FoodOrder order) {
        BeanValidator.validateOrder(order);
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.persist(order);
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    public FoodOrder findById(int orderId) {
        if (orderId <= 0) {
            throw new IllegalArgumentException("orderId must be greater than zero");
        }
        try (Session session = sessionFactory.openSession()) {
            return session.find(FoodOrder.class, orderId);
        }
    }

    public FoodOrder updateStatus(int orderId, String newStatus) {
        String validStatus = BeanValidator.requireNonBlank(newStatus, "newStatus");
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            FoodOrder order = session.find(FoodOrder.class, orderId);
            if (order == null) {
                throw new IllegalArgumentException("FoodOrder not found for ID: " + orderId);
            }
            order.setOrderStatus(validStatus);
            tx.commit();
            return order;
        } catch (RuntimeException ex) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    public boolean deleteById(int orderId) {
        if (orderId <= 0) {
            throw new IllegalArgumentException("orderId must be greater than zero");
        }
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            FoodOrder order = session.find(FoodOrder.class, orderId);
            if (order == null) {
                tx.commit();
                return false;
            }
            session.remove(order);
            tx.commit();
            return true;
        } catch (RuntimeException ex) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }
}
