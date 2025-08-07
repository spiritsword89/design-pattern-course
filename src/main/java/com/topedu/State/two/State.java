package com.topedu.State.two;

public interface State {
    public void pay(Float amount, PaymentService paymentService);
    public void receipt(PaymentService paymentService);
    public void sendProduct(PaymentService paymentService);
}
