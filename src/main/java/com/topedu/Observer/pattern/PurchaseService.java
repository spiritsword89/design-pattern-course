package com.topedu.Observer.pattern;

import com.topedu.Observer.traditional.Payment;

public class PurchaseService implements Observer{
    @Override
    public void update(Payment payment) {
        System.out.println("The purchase record is inserted in to DB: " + payment.toString());
    }
}
