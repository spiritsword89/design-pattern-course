package com.topedu.Observer.pattern;

import com.topedu.Observer.traditional.Payment;

public class PaymentService implements Observer {
    @Override
    public void update(Payment payment) {
        System.out.println("Payment status has been updated from unpaid to paid: " + payment.getId());
    }
}
