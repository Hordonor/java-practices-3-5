package com.example.order.processing.internal;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.processing.OrderProcessingException;

public class OrderValidator {

    public static <T extends Product> void validate(Order<T> order) {
        if (order.getProduct() == null) {
            throw new OrderProcessingException("Замовлення №" + order.getId() + ": немає товару");
        }
        if (order.getQuantity() <= 0) {
            throw new OrderProcessingException("Замовлення №" + order.getId()
                    + ": неправильна кількість " + order.getQuantity());
        }
    }
}
