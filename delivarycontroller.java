package com.prabhat.controller;

import com.prabhat.dao.bussdao;
import com.prabhat.dao.delivarydao;
import com.prabhat.model.Deliverypart;
import com.prabhat.view.helpsupport;


import java.util.concurrent.ExecutionException;

public class delivarycontroller {

    private delivarydao delivarydao = new delivarydao();

    // ✅ Only method: Add card application
    public boolean adduserrequest(Deliverypart Deliverypart) {
        // try {
        //     // Use phone number as unique document ID
        //     delivarydao.addData("Delivery  Partner", "Delivery Partner1", Deliverypart);
        //     return true;
        // } catch (ExecutionException | InterruptedException e) {
        //     e.printStackTrace();
        // }
        return false;
    }
}