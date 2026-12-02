package com.example.order.storage;

import com.example.order.model.Order;
import com.example.order.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class OrderStorage<T extends Product> {
    private final List<Order<T>> orders = new ArrayList<>();

    public synchronized void addOrder(Order<T> order) {
        orders.add(order);
    }

    public synchronized List<Order<T>> getOrders() {
        return new ArrayList<>(orders);
    }

    public synchronized List<Order<T>> findOrders(Predicate<Order<T>> condition) {
        return orders.stream()
                .filter(condition)
                .toList();
    }
}
