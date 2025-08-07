package com.topedu.Observer.pattern;

import com.topedu.Observer.traditional.Payment;

public class ObserverClient {
    public static void main(String[] args) {
        Payment payment = new Payment(1, 11, 111, "S9123456", 199.00f);
        PaymentHandler paymentHandler = new PaymentHandler();
        paymentHandler.onPaymentSuccess(payment);
    }
}
