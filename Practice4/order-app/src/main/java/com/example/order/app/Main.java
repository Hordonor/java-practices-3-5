package com.example.order.app;

import com.example.order.model.Clothing;
import com.example.order.model.Electronics;
import com.example.order.model.Order;
import com.example.order.processing.OrderProcessor;
import com.example.order.storage.OrderStorage;
import com.example.order.threads.OrderThreadManager;

import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        OrderStorage<Electronics> electronicsStorage = new OrderStorage<>();
        OrderStorage<Clothing> clothingStorage = new OrderStorage<>();

        Thread electronicsThread = new Thread(() -> {
            ProductFactory factory = new ProductFactory();
            for (int i = 1; i <= 5; i++) {
                electronicsStorage.addOrder(new Order<>(i, factory.createElectronics(), i));
            }
        });
        Thread clothingThread = new Thread(() -> {
            ProductFactory factory = new ProductFactory();
            for (int i = 6; i <= 10; i++) {
                clothingStorage.addOrder(new Order<>(i, factory.createClothing(), 2));
            }
            clothingStorage.addOrder(new Order<>(11, factory.createClothing(), 0));
        });
        electronicsThread.start();
        clothingThread.start();
        electronicsThread.join();
        clothingThread.join();

        System.out.println("Прийняті замовлення:");
        electronicsStorage.getOrders().forEach(System.out::println);
        clothingStorage.getOrders().forEach(System.out::println);

        List<Order<Electronics>> expensive = electronicsStorage.findOrders(order -> order.getTotalPrice() > 50000);
        System.out.println("\nЗамовлення електроніки дорожчі за 50000: " + expensive.size());

        System.out.println("\nОбробка замовлень:");
        OrderProcessor<Electronics> electronicsProcessor = new OrderProcessor<>();
        OrderProcessor<Clothing> clothingProcessor = new OrderProcessor<>();

        OrderThreadManager threadManager = new OrderThreadManager(3);
        threadManager.processAll(electronicsStorage.getOrders(), electronicsProcessor::processOrder);
        threadManager.processAll(clothingStorage.getOrders(), clothingProcessor::processOrder);
        threadManager.finish();

        System.out.printf("%nСума замовлень електроніки: %.2f%n", electronicsProcessor.getTotalSum());
        System.out.printf("Сума замовлень одягу: %.2f%n", clothingProcessor.getTotalSum());
    }
}
