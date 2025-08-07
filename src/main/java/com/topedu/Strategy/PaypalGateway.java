package com.topedu.Strategy;

public class PaypalGateway implements PaymentGateway {
    @Override
    public void pay(Float amount) {
        System.out.println("Paypal Gateway");
        System.out.println("Send the payment info the Paypal");
        System.out.println("Confirmation message from Paypal");
        System.out.println("Payment started");
    }
}
