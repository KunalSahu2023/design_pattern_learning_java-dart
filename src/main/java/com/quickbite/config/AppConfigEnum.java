package com.quickbite.config;

import java.math.BigDecimal;

public enum AppConfigEnum {
    INSTANCE;

    private final String appName;
    private final BigDecimal gstRate;
    private final BigDecimal deliveryFee;

    AppConfigEnum(){
        this.appName ="Quick Bite";
        this.gstRate = new BigDecimal("0.05");
        this.deliveryFee = new BigDecimal("20.00");
    }

    public String getAppName(){
        return appName;
    }

    public BigDecimal getGstrate(){
        return gstRate;
    }

    public BigDecimal getDeliveryFee(){
        return deliveryFee;
    }
}
