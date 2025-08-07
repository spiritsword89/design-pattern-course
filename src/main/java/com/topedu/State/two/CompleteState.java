package com.topedu.State.two;

public class CompleteState implements State{
    @Override
    public void pay(Float amount, PaymentService paymentService) {
        System.out.println("The order has completed");
    }

    @Override
    public void receipt(PaymentService paymentService) {
        System.out.println("The order has completed");
    }

    @Override
    public void sendProduct(PaymentService paymentService) {
        System.out.println("The order has completed");
    }
}
