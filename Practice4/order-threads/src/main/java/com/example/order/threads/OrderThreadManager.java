package com.example.order.threads;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.processing.OrderProcessingException;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public class OrderThreadManager {
    private final ExecutorService executor;

    public OrderThreadManager(int threadCount) {
        this.executor = Executors.newFixedThreadPool(threadCount);
    }

    public <T extends Product> void processAll(List<Order<T>> orders, Consumer<Order<T>> handler) {
        for (Order<T> order : orders) {
            executor.execute(() -> {
                try {
                    handler.accept(order);
                } catch (OrderProcessingException e) {
                    System.out.println("Помилка обробки. " + e.getMessage());
                }
            });
        }
    }

    public void finish() throws InterruptedException {
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
    }
}
