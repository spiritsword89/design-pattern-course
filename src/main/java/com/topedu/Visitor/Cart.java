package com.topedu.Visitor;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    List<Element> cartList = new ArrayList<>();

    public void add(Element element) {
        cartList.add(element);
    }

    public void doAction(Action action) {
        for (Element element : cartList) {
            element.accept(action);
        }
    }
}
