package com.prabhat.controller;

import com.prabhat.dao.shopdao;
import com.prabhat.model.shopmodel;
import com.prabhat.view.helpsupport;

import java.util.concurrent.ExecutionException;

public class shocontroller {

    private shopdao cardDao = new shopdao();

    // ✅ Only method: Add card application
    public boolean adduserrequest(shopmodel shopModel) {
        try {
            // Use phone number as unique document ID
            cardDao.addData("Shopkeeper", "Shopkeeper1", shopModel);
            return true;
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }
        return false;
    }
}