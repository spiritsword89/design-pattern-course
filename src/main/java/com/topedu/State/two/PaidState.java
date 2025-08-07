package com.topedu.State.two;

public class PaidState implements State{
    @Override
    public void pay(Float amount, PaymentService paymentService) {
        System.out.println("The product has already been paid, please do not repeat this process");
    }

    @Override
    public void receipt(PaymentService paymentService) {
        System.out.println("Receipt is now being generated, please be patient");
        paymentService.setState(new ReceiptState());
    }

    @Override
    public void sendProduct(PaymentService paymentService) {
        System.out.println("The product can only be sent out after it ias receipted.");
    }
}
