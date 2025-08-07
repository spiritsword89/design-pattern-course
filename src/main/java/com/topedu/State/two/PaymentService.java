package com.topedu.State.two;

public class PaymentService {

    private State state;

    public PaymentService() {
        this.state = new UnpaidState();
    }

    public void setState(State state) {
        this.state = state;
    }

    public void pay(Float amount) {
        state.pay(amount, this);
    }

    public void receipt() {
        state.receipt(this);
    }

    public void sendProduct() {
        state.sendProduct(this);
    }
}
