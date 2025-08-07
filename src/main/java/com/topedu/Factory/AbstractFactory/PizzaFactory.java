package com.topedu.Factory.AbstractFactory;

import com.topedu.Factory.FactoryMethod.Pizza;

public interface PizzaFactory {
    public Pizza createPizza(String orderType);
}
