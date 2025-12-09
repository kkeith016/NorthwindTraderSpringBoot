package com.pluralsight.NorthwindTradersSpringBoot;

import com.pluralsight.NorthwindTradersSpringBoot.Product;
import java.util.List;



public interface ProductDao {


    void add(Product product);

    List<Product> getAll();
}
