package com.topedu.Factory.FactoryMethod;

public class CaliforniaCheesePizza extends Pizza{
    @Override
    public void prepare() {
        setName("California Cheese Pizza");
        System.out.println("California Cheese Pizza Preparation");
    }
}
