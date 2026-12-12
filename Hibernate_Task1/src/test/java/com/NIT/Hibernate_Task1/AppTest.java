package com.NIT.Hibernate_Task1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.NIT.Hibernate_Task1.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 tests verifying Hibernate SessionFactory initialization and lifecycle.
 */
class AppTest {

    @Test
    void buildsOpenSessionFactoryAndExecutesNativeProbe() {
        SessionFactory sf = HibernateUtil.buildSessionFactory(HibernateUtil.H2_CONFIG);
        assertTrue(sf.isOpen());
        try (Session session = sf.openSession()) {
            assertTrue(session.isOpen());
            assertEquals(1, session.createNativeQuery("SELECT 1", Integer.class).getSingleResult());
        }
        sf.close();
        assertFalse(sf.isOpen());
    }

    @Test
    void rejectsBlankConfigResourcePath() {
        assertThrows(IllegalArgumentException.class, () -> HibernateUtil.buildSessionFactory(" "));
    }
}
