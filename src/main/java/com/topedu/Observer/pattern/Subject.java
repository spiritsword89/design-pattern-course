package com.topedu.Observer.pattern;

import com.topedu.Observer.traditional.Payment;

public interface Subject {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(Payment payment);
}
