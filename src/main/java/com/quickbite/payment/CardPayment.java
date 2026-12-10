package com.quickbite.payment;

import java.math.BigDecimal;
import java.util.UUID;

class CardPayment implements PaymentMethod{
    @Override
    public PaymentType type() {
        return PaymentType.CARD;
    }

    @Override
    public PaymentResult pay(BigDecimal amount) {
        String txnId = "CARD-"+ UUID.randomUUID().toString().substring(0, 8);
        return PaymentResult.ok(txnId, "Paid ₹"+amount+" by Card");
    }
}
