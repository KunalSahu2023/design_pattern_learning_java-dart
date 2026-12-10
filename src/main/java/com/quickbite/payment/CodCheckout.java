package com.quickbite.payment;

public class CodCheckout extends Checkout{
    @Override
    protected PaymentMethod createPaymentMethod() {
        return new CashOnDelivery();
    }
}
