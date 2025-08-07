package com.topedu.Factory.SimpleFactory;

public class ClassicPizza extends Pizza{
    @Override
    public void prepare() {
        System.out.println("Prepare Classic Pizza");
    }
}
