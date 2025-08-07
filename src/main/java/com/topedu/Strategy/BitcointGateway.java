package com.topedu.Strategy;

public class BitcointGateway implements PaymentGateway {
    @Override
    public void pay(Float amount) {
        System.out.println("Bitcoint payment");
        System.out.println("Connect to virtual wallet");
        System.out.println("Validating the account information");
        System.out.println("Transfer the coins");
    }
}
