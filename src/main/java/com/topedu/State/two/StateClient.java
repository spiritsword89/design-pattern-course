package com.topedu.State.two;

public class StateClient {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        paymentService.pay(300.00f);
        paymentService.receipt();
        paymentService.sendProduct();

        paymentService.receipt();
    }
}
