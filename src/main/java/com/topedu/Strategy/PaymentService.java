package com.topedu.Strategy;

public class PaymentService {
    private PaymentGateway paymentGateway;

    public void selectGateway(PaymentGateway gateway) {
        this.paymentGateway = gateway;
    }

    public void pay(Float amount) {
        paymentGateway.pay(amount);
    }
}
