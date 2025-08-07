package com.topedu.Observer.traditional;

public class PurchaseService {
    public void update(Payment payment) {
        System.out.println("Insert purchase record into DB: " + payment.getId());
    }
}
