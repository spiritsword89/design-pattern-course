package com.topedu.State.two;

public class ReceiptState implements State{
    @Override
    public void pay(Float amount, PaymentService paymentService) {
        System.out.println("Wrong action.");
    }

    @Override
    public void receipt(PaymentService paymentService) {
        System.out.println("Receipt has already been generated, please do not repeat the same process");
    }

    @Override
    public void sendProduct(PaymentService paymentService) {
        System.out.println("The product is now being packed and will be sent out soon");
        paymentService.setState(new CompleteState());
    }
}
