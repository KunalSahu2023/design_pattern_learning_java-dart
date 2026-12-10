package com.quickbite;

import com.quickbite.config.AppConfig;
import com.quickbite.config.AppConfigEnum;

/**
 * Singleton Design Pattern
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Singleton Pattern....");
        AppConfig c1 = AppConfig.getInstance();
        AppConfig c2 = AppConfig.getInstance();

        System.out.println("Welcome to "+ c1.getAppName());
        System.out.println("GST: "+c1.getGstRate() + " Delivery Fees: ₹"+c1.getDeliveryFee());
        System.out.println("Same instance? "+(c1==c2));
    }
}
