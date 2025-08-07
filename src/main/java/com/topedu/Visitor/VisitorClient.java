package com.topedu.Visitor;

import java.util.Date;

public class VisitorClient {
    public static void main(String[] args) {
        Cart cart = new Cart();
        Book jjThompson = new Book("Alient 4", "JJ Thompson", 45f, 10, new Date());
        Computer computer = new Computer("Intel", "Geforce", 16, "Dell", "LL", 1100f);

        cart.add(jjThompson);
        cart.add(computer);

//        ShopDetailAction shopDetailAction = new ShopDetailAction();
        DataProcessAction dataProcessAction = new DataProcessAction();

        cart.doAction(dataProcessAction);
    }
}
