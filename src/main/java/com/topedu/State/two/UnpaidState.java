package com.topedu.State.two;

public class UnpaidState implements State {
    @Override
    public void pay(Float amount, PaymentService paymentService) {
        System.out.println("Payment is now starting: " + amount);
        paymentService.setState(new PaidState());
    }

    @Override
    public void receipt(PaymentService paymentService) {
        System.out.println("The items are not paid yet, we cannot generate receipt.");
    }

    @Override
    public void sendProduct(PaymentService paymentService) {
        System.out.println("The items are not paid yet, we cannot send out the product.");
    }
}
