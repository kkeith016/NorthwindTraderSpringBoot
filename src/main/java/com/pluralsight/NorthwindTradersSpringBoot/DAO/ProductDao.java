package com.pluralsight.NorthwindTradersSpringBoot.DAO;

import com.pluralsight.NorthwindTradersSpringBoot.Model.Product;
import java.util.List;

public interface ProductDao {

    void add(Product product);

    Product makeProduct();

    List<Product> getAll();

    List<Product> getByProductName();

    List<Product> getByCategory();

    List<Product> getByPrice();

    Product getByProductID();

    void delete();
}
