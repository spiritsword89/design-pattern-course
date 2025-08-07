package com.topedu.Factory.SimpleFactory;

public class CheesePizza extends Pizza{
    @Override
    public void prepare() {
        System.out.println("Preparing Cheese Pizza");
    }
}
