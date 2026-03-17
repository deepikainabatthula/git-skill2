package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Creating Products
        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 1200, 50);
        Product p3 = new Product("Keyboard", "Mechanical Keyboard", 3500, 25);
        Product p4 = new Product("Monitor", "24 inch LED Monitor", 15000, 15);
        Product p5 = new Product("Headphones", "Bluetooth Headphones", 2500, 30);
        Product p6 = new Product("Webcam", "HD USB Webcam", 1800, 20);

        // Saving products
        dao.saveProduct(p1);
        dao.saveProduct(p2);
        dao.saveProduct(p3);
        dao.saveProduct(p4);
        dao.saveProduct(p5);
        dao.saveProduct(p6);

        // Fetch product with ID = 1
        Product product = dao.getProduct(1);

        if (product != null) {
            System.out.println("Product Name: " + product.getName());
        }

        // Update product
        dao.updateProduct(1, 72000, 8);

        // Delete product
        dao.deleteProduct(2);
    }
}