package com.quickbite.payment;

import java.math.BigDecimal;

public interface PaymentMethod {
    PaymentType type();
    PaymentResult pay(BigDecimal amount);
}
