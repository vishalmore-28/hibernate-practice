package com.NIT.Hibernate_Task2;

import com.NIT.Hibernate_Task2.dao.FoodOrderDao;
import com.NIT.Hibernate_Task2.entity.FoodOrder;
import com.NIT.Hibernate_Task2.util.HibernateUtil;
import org.hibernate.SessionFactory;

/**
 * Entry point demonstrating transactional Hibernate entity persistence,
 * retrieval, and status update for FoodOrder.
 */
public class App {

    public static void main(String[] args) {
        System.out.println("=== Hibernate_Task2: JPA Entity Mapping & FoodOrder CRUD ===");
        try (SessionFactory sessionFactory = HibernateUtil.buildWithFallback()) {
            FoodOrderDao dao = new FoodOrderDao(sessionFactory);

            // Reset demo row if it already exists from a prior run
            dao.deleteById(1001);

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
            order.setTotalAmount(480.00);

            dao.save(order);
            System.out.println("Saved -> " + dao.findById(1001));

            FoodOrder updated = dao.updateStatus(1001, "DELIVERED");
            System.out.println("Updated Status -> " + updated.getOrderStatus());
        }
    }
}
