package com.topedu.Observer.pattern;

import com.topedu.Observer.traditional.Payment;

import java.util.ArrayList;
import java.util.List;


public class PaymentHandler implements Subject {

    private List<Observer> observers = new ArrayList<Observer>();

    public PaymentHandler() {
        observers.add(new PaymentService());
        observers.add(new PurchaseService());
        observers.add(new UserService());
    }

    public void onPaymentSuccess(Payment payment) {
        this.notifyObservers(payment);
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(Payment payment) {
        for(Observer observer : observers) {
            observer.update(payment);
        }
    }
}
