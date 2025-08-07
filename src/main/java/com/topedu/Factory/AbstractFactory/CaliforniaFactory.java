package com.topedu.Factory.AbstractFactory;

import com.topedu.Factory.FactoryMethod.*;

public class CaliforniaFactory implements PizzaFactory{
    @Override
    public Pizza createPizza(String orderType) {
        Pizza pizza = null;
        if(orderType.equalsIgnoreCase("cheese")) {
            pizza = new CaliforniaCheesePizza();
        } else if (orderType.equalsIgnoreCase("classic")) {
            pizza = new CaliforniaClassicPizza();
        }
        return pizza;
    }
}
