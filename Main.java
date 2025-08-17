package com.prabhat;


import com.prabhat.configuration.FirebaseInitialization;
import com.prabhat.view.HomePageAd;
import com.prabhat.view.LoginPage_DP;
import com.prabhat.view.SupportPage_DP;
import com.prabhat.view.VerifiedPopupAd;
import com.prabhat.view.WelcomePage_DP;
import com.prabhat.view.homepage;
import com.prabhat.view.selectrolePage;
// import com.vivek.view.newLogin_bo;
import com.prabhat.view.verifyAd;
import com.prabhat.view.welcomePage;
import com.prabhat.view.LoginRoleSelectionPage;

import javafx.application.Application;

public class Main  {
    public static void main(String[] args) {
        try{
            FirebaseInitialization.intializeFirebase();
        }catch(Exception e){
            e.printStackTrace();
        }
        System.out.println("Hello world!");
        Application.launch(welcomePage.class,args);
    }
}