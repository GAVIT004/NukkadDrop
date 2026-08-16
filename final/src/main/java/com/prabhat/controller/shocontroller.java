package com.prabhat.controller;

import java.util.List;
import java.util.concurrent.ExecutionException;

import com.prabhat.dao.OrderDAO;
import com.prabhat.dao.shopdao;
import com.prabhat.model.OrderData; // Added missing import
import com.prabhat.model.shopmodel;

public class shocontroller {

    private shopdao cardDao = new shopdao();

    /**
     * Registers/Adds a Shopkeeper
     */
    public boolean adduserrequest(shopmodel shopModel) {
        try {
            cardDao.addData(shopModel);
            return true;
        } catch (ExecutionException | InterruptedException e) {
            System.err.println("Error saving shopkeeper data: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Fetches all shopkeepers from the DAO
     */
    public List<shopmodel> getAllShopkeepers() {
        try {
            // Assuming your shopdao has a method like getAllShopkeepers() or similar
            return cardDao.getAllShopkeepers();
        } catch (Exception e) {
            System.err.println("Error fetching shopkeeper data: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    // Inside shocontroller.java
// Inside shocontroller.java

public List<OrderData> getOrdersByShopkeeper(String shopkeeperEmail) {
    return new OrderDAO().getOrdersByUserEmail(shopkeeperEmail);
}
}