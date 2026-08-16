package com.prabhat.controller;

import java.util.ArrayList;
import java.util.List;
import com.prabhat.dao.ProductDao;
import com.prabhat.model.Product;

public class ProductController {

    private ProductDao prodDao = new ProductDao();

    /**
     * Fetches the list of products from Firestore.
     * Returns an empty list instead of null to prevent UI crashes.
     */
    public List<Product> getProdDataList(String doctrack_collection) {
        try {
            List<Product> list = prodDao.getDataList(doctrack_collection);
            return (list != null) ? list : new ArrayList<>();
        } catch (Exception e) {
            System.err.println("Error in ProductController: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>(); // Return empty list on failure
        }
    }

    /**
     * Optional: Add a method to save products if needed in the UI
     */
    public void addProduct(Product product) {
        try {
            prodDao.saveProduct(product);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}