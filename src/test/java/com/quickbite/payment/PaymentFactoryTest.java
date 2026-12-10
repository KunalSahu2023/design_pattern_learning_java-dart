package com.quickbite.payment;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PaymentFactoryTest {

    @ParameterizedTest
    @EnumSource(PaymentType.class)
    void createsMethodForEveryType(PaymentType type) {
        assertEquals(type, PaymentFactory.create(type).type());
    }

    @Test
    void parsesUserInput() {
        assertInstanceOf(UpiPayment.class, PaymentFactory.create(" upi "));
    }

    @Test
    void rejectsUnknownType() {
        assertThrows(IllegalArgumentException.class, () -> PaymentFactory.create("BITCOIN"));
    }

    @Test
    void codFailsAboveLimit() {
        PaymentResult result = PaymentFactory.create(PaymentType.COD).pay(new BigDecimal("2500.00"));
        assertFalse(result.success());
    }

    @Test
    void upiReturnsTxnId() {
        PaymentResult result = PaymentFactory.create(PaymentType.UPI).pay(new BigDecimal("100.00"));
        assertTrue(result.success());
        assertTrue(result.txnId().startsWith("UPI-"));
    }
}