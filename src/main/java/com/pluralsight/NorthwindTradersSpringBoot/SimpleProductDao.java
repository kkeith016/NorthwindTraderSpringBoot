package com.pluralsight.NorthwindTradersSpringBoot;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SimpleProductDao implements ProductDao {
    private List<Product> products;

    public SimpleProductDao() {
        this.products = new ArrayList<>();
        this.products.add(new Product(1, "DayQuil", "Medicine", 10));
        this.products.add(new Product(1, "Coffee", "Beverage", 5));
        this.products.add(new Product(1, "Coco-cola", "Beverage", 2));
        this.products.add(new Product(1, "Iphone", "phone", 1500));
    }

    @Override
    public void add(Product product) {
        this.products.add(product);
    }

    @Override
    public List<Product> getAll() {
        return this.products;
    }
}