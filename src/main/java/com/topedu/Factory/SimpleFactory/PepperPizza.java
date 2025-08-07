package com.topedu.Factory.SimpleFactory;

public class PepperPizza extends Pizza {
    @Override
    public void prepare() {
        System.out.println("Preparing Pepper Pizza");
    }
}
