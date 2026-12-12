package com.NIT.Hibernate_Task2.validation;

import com.NIT.Hibernate_Task2.entity.FoodOrder;
import java.util.Objects;

/**
 * Shared validation helpers for FoodOrder entities before persistence.
 */
public final class BeanValidator {

    private BeanValidator() {
    }

    public static void validateOrder(FoodOrder order) {
        Objects.requireNonNull(order, "order must not be null");
        if (order.getOrderId() <= 0) {
            throw new IllegalArgumentException("orderId must be greater than zero");
        }
        requireNonBlank(order.getCustomerName(), "customerName");
        requireNonBlank(order.getCustomerPhone(), "customerPhone");
        requireNonBlank(order.getFoodItem(), "foodItem");
        if (order.getQuantity() <= 0) {
            throw new IllegalArgumentException("quantity must be greater than zero");
        }
        requireNonBlank(order.getOrderStatus(), "orderStatus");
        if (order.getTotalAmount() <= 0.0) {
            throw new IllegalArgumentException("totalAmount must be greater than zero");
        }
    }

    public static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be null or blank");
        }
        return value.trim();
    }
}
