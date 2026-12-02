package com.example.order.processing;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.processing.internal.OrderValidator;

public class OrderProcessor<T extends Product> {
    private double totalSum = 0;

    public void processOrder(Order<T> order) {
        OrderValidator.validate(order);
        addToTotal(order.getTotalPrice());
        System.out.printf("[%s] Замовлення №%d: %s x%d, сума %.2f%n",
                Thread.currentThread().getName(), order.getId(),
                order.getProduct().getName(), order.getQuantity(), order.getTotalPrice());
    }

    private synchronized void addToTotal(double sum) {
        totalSum += sum;
    }

    public synchronized double getTotalSum() {
        return totalSum;
    }
}
