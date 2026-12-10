package com.quickbite.payment;

import java.math.BigDecimal;

public abstract class Checkout {

    protected abstract PaymentMethod createPaymentMethod();

    public final PaymentResult checkout(BigDecimal amount){
        if (amount.signum() <= 0){
            return PaymentResult.failed("Amount must be positive");
        }

       PaymentMethod method = createPaymentMethod();
        System.out.println("[Checkout] paying ₹"+amount+ " with "+method.type());
        return method.pay(amount);
    }
}
