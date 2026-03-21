package com.klef.hibernate.main;

import com.klef.hibernate.dao.ProductDAO;
import com.klef.hibernate.entity.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT MULTIPLE RECORDS
        dao.insertProduct(new Product("Laptop", "Gaming Laptop", 75000, 10));
        dao.insertProduct(new Product("Mobile", "Android Phone", 20000, 20));

        // FETCH
        Product p = dao.getProduct(1);
        if (p != null) {
            System.out.println("Fetched: " + p.getName());
        }

        // UPDATE
        dao.updateProduct(1, 80000, 5);

        // DELETE
        dao.deleteProduct(2);

        System.out.println("CRUD Operations Done");
    }
}