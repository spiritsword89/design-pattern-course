package com.topedu.State.one;

/**
 *  This is a bad design because it involves lots of if else condition checks.
 *  This violates the open/close principle, whenever a new state is introduced, the existing code must be changed.
 */
public class PaymentService {
    // invoice state introduce
    private Integer state; // 0: Unpaid; 1: Paid; 2: Receipted

    public void pay(Float amount) {
        if (state == 0) {
            System.out.println("Payment started");
        } else if (state == 1) {
            System.out.println("Payment has already been completed");
        } else if (state == 2) {
            System.out.println("Wrong! The receipt has already been generated");
        }
    }

    public void receipt() {

    }

    public void sendProduct() {

    }
}
