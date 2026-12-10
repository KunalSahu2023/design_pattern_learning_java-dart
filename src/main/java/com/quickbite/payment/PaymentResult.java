package com.quickbite.payment;

public record PaymentResult(boolean success, String txnId, String msg){

    public static PaymentResult ok(String txnId, String msg){
        return new PaymentResult(true, txnId, msg);
    }

    public static PaymentResult failed(String msg){
        return new PaymentResult(false, null, msg);
    }
}
