package com.NIT.Hibernate_Task1;

import com.NIT.Hibernate_Task1.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

/**
 * Entry point verifying Hibernate Configuration loading, SessionFactory creation,
 * database connectivity check, and clean resource shutdown.
 */
public class App {

    public static void main(String[] args) {
        System.out.println("=== Hibernate_Task1: SessionFactory Bootstrap & Lifecycle ===");
        try (SessionFactory sessionFactory = HibernateUtil.buildWithFallback();
             Session session = sessionFactory.openSession()) {
            Integer probe = session.createNativeQuery("SELECT 1", Integer.class).getSingleResult();
            System.out.println("SessionFactory open -> " + sessionFactory.isOpen());
            System.out.println("Session connected -> " + session.isOpen());
            System.out.println("Database probe (SELECT 1) -> " + probe);
        }
    }
}
