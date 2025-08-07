package com.topedu.Factory.FactoryMethod;

public class CaliforniaClassicPizza extends Pizza{
    @Override
    public void prepare() {
        setName("California Classic Pizza");
        System.out.println("California Classic Pizza Preparation");
    }
}
