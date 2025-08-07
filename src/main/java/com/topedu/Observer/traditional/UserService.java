package com.topedu.Observer.traditional;

public class UserService {
    public void update(Payment payment) {
        System.out.println("User shopping point: 100; " + payment.getUserId());
    }
}
