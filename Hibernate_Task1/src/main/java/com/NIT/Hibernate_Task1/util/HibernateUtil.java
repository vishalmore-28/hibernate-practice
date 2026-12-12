package com.NIT.Hibernate_Task1.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Builds Hibernate SessionFactory instances from classpath configuration files.
 */
public final class HibernateUtil {

    public static final String ORACLE_CONFIG = "com/NIT/Hibernate_Task1/hibernate.cfg.xml";
    public static final String H2_CONFIG = "com/NIT/Hibernate_Task1/hibernate-h2.cfg.xml";

    private HibernateUtil() {
    }

    public static SessionFactory buildSessionFactory(String configResource) {
        if (configResource == null || configResource.isBlank()) {
            throw new IllegalArgumentException("configResource must not be null or blank");
        }
        Configuration configuration = new Configuration();
        configuration.configure(configResource.trim());
        return configuration.buildSessionFactory();
    }

    public static SessionFactory buildWithFallback() {
        String requested = System.getProperty("hibernate.config");
        if (requested != null && !requested.isBlank()) {
            return buildSessionFactory(requested);
        }
        try {
            return buildSessionFactory(ORACLE_CONFIG);
        } catch (RuntimeException ex) {
            return buildSessionFactory(H2_CONFIG);
        }
    }
}
