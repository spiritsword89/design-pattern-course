package com.topedu.Factory.AbstractFactory;

import com.topedu.Factory.FactoryMethod.NewYorkCheesePizza;
import com.topedu.Factory.FactoryMethod.NewYorkClassicPizza;
import com.topedu.Factory.FactoryMethod.Pizza;

public class NewYorkFactory implements PizzaFactory {
    @Override
    public Pizza createPizza(String orderType) {
        Pizza pizza = null;
        if(orderType.equalsIgnoreCase("cheese")) {
            pizza = new NewYorkCheesePizza();
        } else if (orderType.equalsIgnoreCase("classic")) {
            pizza = new NewYorkClassicPizza();
        }
        return pizza;
    }
}
