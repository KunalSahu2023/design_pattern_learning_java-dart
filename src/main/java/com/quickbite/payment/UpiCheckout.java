package com.quickbite.payment;

public class UpiCheckout extends Checkout{
    @Override
    protected PaymentMethod createPaymentMethod() {
        return new UpiPayment();
    }
}
