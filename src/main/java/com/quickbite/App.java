package com.quickbite;

import com.quickbite.config.AppConfig;
import com.quickbite.payment.Checkout;
import com.quickbite.payment.CodCheckout;
import com.quickbite.payment.PaymentFactory;
import com.quickbite.payment.PaymentMethod;
import com.quickbite.payment.PaymentResult;
import com.quickbite.payment.PaymentType;
import com.quickbite.payment.UpiCheckout;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class App {
    public static void main(String[] args){
        AppConfig config = AppConfig.getInstance();
        System.out.println("Welcome to " + config.getAppName());

        BigDecimal food = new BigDecimal("450.00");
        BigDecimal gst = food.multiply(config.getGstRate()).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = food.add(gst).add(config.getDeliveryFee());
        System.out.println("Food ₹" + food + " + GST ₹" + gst + " + Delivery ₹" + config.getDeliveryFee() + " = ₹" + total);

        for (PaymentType type : PaymentType.values()) {
            PaymentMethod method = PaymentFactory.create(type);
            PaymentResult result = method.pay(total);
            System.out.println(type + " -> " + result);
        }

        PaymentResult bigCod = PaymentFactory.create("cod").pay(new BigDecimal("2500.00"));
        System.out.println("COD ₹2500 -> " + bigCod);

        System.out.println("--- GoF Factory Method ---");
        Checkout upi = new UpiCheckout();
        Checkout cod = new CodCheckout();
        System.out.println(upi.checkout(total));
        System.out.println(cod.checkout(new BigDecimal("-5")));
    }
}
