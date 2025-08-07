package com.topedu.Factory.FactoryMethod;

public class NewYorkCheesePizza extends Pizza{
    @Override
    public void prepare() {
        setName("New York Cheese Pizza");
        System.out.println("New York Cheese Pizza Preparation");
    }
}
