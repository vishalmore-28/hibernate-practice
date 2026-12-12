package com.NIT.Hibernate_Task2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.NIT.Hibernate_Task2.dao.FoodOrderDao;
import com.NIT.Hibernate_Task2.entity.FoodOrder;
import com.NIT.Hibernate_Task2.util.HibernateUtil;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 tests verifying Hibernate FoodOrder persistence, retrieval, updates, and validation.
 */
class AppTest {

    @Test
    void persistsRetrievesAndUpdatesFoodOrderCleanly() {
        try (SessionFactory sf = HibernateUtil.buildSessionFactory(HibernateUtil.H2_CONFIG)) {
            FoodOrderDao dao = new FoodOrderDao(sf);

            FoodOrder order = new FoodOrder();
            order.setOrderId(1001);
            order.setCustomerName("Vishal More");
            order.setCustomerPhone("9876543210");
            order.setFoodItem("Paneer Biryani");
            order.setQuantity(2);
            order.setOrderType("Online Delivery");
            order.setRestaurantName("Spice Garden Restaurant");
            order.setPaymentMethod("UPI");
            order.setDeliveryAddress("Ameerpet, Hyderabad");
            order.setOrderStatus("PLACED");
            order.setTotalAmount(480.0);

            dao.save(order);
            FoodOrder found = dao.findById(1001);
            assertNotNull(found);
            assertEquals("Paneer Biryani", found.getFoodItem());
            assertEquals("PLACED", found.getOrderStatus());

            FoodOrder updated = dao.updateStatus(1001, "DELIVERED");
            assertEquals("DELIVERED", updated.getOrderStatus());
        }
    }

    @Test
    void rejectsInvalidFoodOrderFieldsBeforePersistence() {
        try (SessionFactory sf = HibernateUtil.buildSessionFactory(HibernateUtil.H2_CONFIG)) {
            FoodOrderDao dao = new FoodOrderDao(sf);
            FoodOrder invalid = new FoodOrder();
            invalid.setOrderId(0);
            assertThrows(IllegalArgumentException.class, () -> dao.save(invalid));
            assertThrows(IllegalArgumentException.class, () -> dao.findById(-1));
        }
    }
}
