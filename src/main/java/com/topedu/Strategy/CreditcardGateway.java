package com.topedu.Strategy;

public class CreditcardGateway implements PaymentGateway {
    @Override
    public void pay(Float amount) {
        System.out.println("Credit Card");
        System.out.println("Validating the card details");
        System.out.println("Payment started");
    }
}
