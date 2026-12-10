package com.quickbite.config;

import java.math.BigDecimal;
public final class AppConfig {

    private final String appName;
    private final BigDecimal gstRate;
    private final BigDecimal deliveryFee;
    private final BigDecimal codLimit;

    // Rule 1: Private Constructor
    private AppConfig(){
        this.appName = "Quick Bite";
        this.gstRate = new BigDecimal("0.05");
        this.deliveryFee = new BigDecimal("20.00");
        this.codLimit = new BigDecimal("2000.00");
        System.out.println("[AppConfig Created]");
    }

    // Rule 2: the instance lives in the holder class, loaded lazy  by th JVM

    private static class Holder{
        private static final AppConfig INSTANCE = new AppConfig();
    }

    // Rule 3: global access point
    public static AppConfig getInstance(){
        return Holder.INSTANCE;
    }

    public String getAppName(){
        return appName;
    }
    public BigDecimal getGstRate(){
        return gstRate;
    }
    public BigDecimal getDeliveryFee(){
        return deliveryFee;
    }
    public  BigDecimal getCodLimit(){ return codLimit;}
}
