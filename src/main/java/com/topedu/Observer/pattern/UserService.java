package com.topedu.Observer.pattern;

import com.topedu.Observer.traditional.Payment;

public class UserService implements Observer {
    @Override
    public void update(Payment payment) {
        System.out.println("User shopping point: 100, " + payment.getUserId());
    }
}
