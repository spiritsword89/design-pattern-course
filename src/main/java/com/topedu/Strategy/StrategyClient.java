package com.topedu.Strategy;

public class StrategyClient {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        paymentService.selectGateway(new CreditcardGateway());
        paymentService.pay(300.00f);
    }
}
