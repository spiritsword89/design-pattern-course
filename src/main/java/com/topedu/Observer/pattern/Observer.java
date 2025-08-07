package com.topedu.Observer.pattern;

import com.topedu.Observer.traditional.Payment;

public interface Observer {
    public void update(Payment payment);
}
