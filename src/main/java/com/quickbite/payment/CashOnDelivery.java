package com.quickbite.payment;

import com.quickbite.config.AppConfig;

import java.math.BigDecimal;

class CashOnDelivery implements PaymentMethod {
    @Override
    public PaymentType type() {
        return PaymentType.COD;
    }

    @Override
    public PaymentResult pay(BigDecimal amount) {
        BigDecimal limit = AppConfig.getInstance().getCodLimit();

        if (amount.compareTo(limit) > 0) {
            return PaymentResult.failed("COD not allowed above " + limit);
        }
        return PaymentResult.ok(null, "Pay ₹" + amount + " in cash on delivery");
    }
}
