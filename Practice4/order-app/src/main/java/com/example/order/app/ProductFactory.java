package com.example.order.app;

import com.example.order.model.Clothing;
import com.example.order.model.Electronics;
import com.github.javafaker.Faker;

public class ProductFactory {
    private final Faker faker = new Faker();

    public Electronics createElectronics() {
        return Electronics.builder()
                .name(faker.options().option("Laptop", "Smartphone", "Headphones", "Monitor"))
                .price(faker.number().randomDouble(2, 1000, 50000))
                .brand(faker.company().name())
                .warrantyMonths(faker.number().numberBetween(6, 37))
                .build();
    }

    public Clothing createClothing() {
        return Clothing.builder()
                .name(faker.options().option("T-shirt", "Jeans", "Jacket", "Hoodie"))
                .price(faker.number().randomDouble(2, 200, 5000))
                .size(faker.options().option("S", "M", "L", "XL"))
                .color(faker.color().name())
                .build();
    }
}
