package com.quickbite.payment;

public final class PaymentFactory {

    private PaymentFactory(){}

    public static PaymentMethod create(PaymentType type){
        return switch(type){
            case UPI -> new UpiPayment();
            case CARD -> new CardPayment();
            case COD -> new CashOnDelivery();
        };
    }

    public static PaymentMethod create(String input){
        try{
            return create(PaymentType.valueOf(input.trim().toUpperCase()));
        } catch(IllegalArgumentException e){
            throw new IllegalArgumentException("Unknown payment type: "+input);
        }
    }
}
