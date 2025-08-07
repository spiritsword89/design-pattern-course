package com.topedu.Factory.FactoryMethod;

public class NewYorkClassicPizza extends Pizza{
    @Override
    public void prepare() {
        setName("New York Classic Pizza");
        System.out.println("New York Classic Pizza");
    }
}
