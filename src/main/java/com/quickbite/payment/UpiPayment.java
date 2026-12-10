package com.quickbite.payment;

import java.math.BigDecimal;
import java.util.UUID;

class UpiPayment implements PaymentMethod{

    @Override
    public PaymentType type() {
        return PaymentType.UPI;
    }

    @Override
    public PaymentResult pay(BigDecimal amount) {
      String txnId = "UPI-"+ UUID.randomUUID().toString().substring(0, 8);
      return PaymentResult.ok(txnId, "Paid ₹"+amount+" via UPI");
    }
}
