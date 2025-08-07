package com.topedu.Decorator;

public class Coffee extends Drink{
    @Override
    public Float cost() {
        return super.getPrice();
    }
}
