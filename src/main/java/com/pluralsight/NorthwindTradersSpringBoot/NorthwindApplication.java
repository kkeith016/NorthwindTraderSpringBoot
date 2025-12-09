package com.pluralsight.NorthwindTradersSpringBoot;

import com.pluralsight.NorthwindTradersSpringBoot.DAO.ProductDao;
import com.pluralsight.NorthwindTradersSpringBoot.Model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

    @Component
    public class NorthwindApplication implements CommandLineRunner {

        @Autowired
        private ProductDao productDao;

        @Override
        public void run(String... args) throws Exception {

            System.out.println("Northwind Application Started!\n");

            for (Product product : productDao.getAll()) {
                System.out.println(product);
            }
        }
    }
