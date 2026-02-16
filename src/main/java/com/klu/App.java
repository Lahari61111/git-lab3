package com.klu;

import com.klu.dao.ProductDAO;
import com.klu.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // =========================
        // 1. INSERT MULTIPLE PRODUCTS
        // =========================
        dao.saveProduct(new Product("Laptop", "Gaming Laptop", 75000, 10));
        dao.saveProduct(new Product("Mobile", "Android Phone", 25000, 20));
        dao.saveProduct(new Product("Keyboard", "Mechanical Keyboard", 3000, 15));
        dao.saveProduct(new Product("Mouse", "Wireless Mouse", 800, 40));
        dao.saveProduct(new Product("Chair", "Office Chair", 5000, 12));
        dao.saveProduct(new Product("Table", "Study Table", 7000, 5));
        dao.saveProduct(new Product("Pen", "Blue Ink Pen", 20, 200));
        dao.saveProduct(new Product("Notebook", "College Notebook", 60, 100));

        System.out.println("Products inserted successfully");

        // =========================
        // 2. RETRIEVE PRODUCT
        // =========================
        Product product = dao.getProduct(1);
        if (product != null) {
            System.out.println("Retrieved: " + product.getName() +
                    " Price: " + product.getPrice());
        }

        // =========================
        // 3. UPDATE PRODUCT
        // =========================
        if (product != null) {
            product.setPrice(70000);
            product.setQuantity(8);
            dao.updateProduct(product);
            System.out.println("Product updated");
        }

        // =========================
        // 4. HQL OPERATIONS
        // =========================
        System.out.println("\n--- Sort By Price ASC ---");
        dao.sortByPriceAsc();

        System.out.println("\n--- Sort By Price DESC ---");
        dao.sortByPriceDesc();

        System.out.println("\n--- Sort By Quantity DESC ---");
        dao.sortByQuantityDesc();

        System.out.println("\n--- First 3 Products (Pagination) ---");
        dao.firstThreeProducts();

        System.out.println("\n--- Next 3 Products (Pagination) ---");
        dao.nextThreeProducts();

        System.out.println("\n--- Total Product Count ---");
        dao.countTotalProducts();

        System.out.println("\n--- Min & Max Price ---");
        dao.findMinMaxPrice();

        // =========================
        // 5. DELETE (COMMENTED FOR NOW)
        // =========================
        // dao.deleteProduct(2);
        // System.out.println("Product deleted");

        System.out.println("\nAll operations completed successfully.");
    }
}