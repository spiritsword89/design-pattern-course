package com.topedu.Factory.FactoryMethod;

public class CaliforniaOrderPizza extends OrderPizza {
    @Override
    protected Pizza createPizza(String orderType) {
        Pizza pizza = null;
        if(orderType.equalsIgnoreCase("cheese")) {
            pizza = new CaliforniaCheesePizza();
        } else if (orderType.equalsIgnoreCase("classic")) {
            pizza = new CaliforniaClassicPizza();
        }
        return pizza;
    }
}
