package com.topedu.Bridging;

public class PhoneClient {
    public static void main(String[] args) {
        Apple apple = new Apple();

        UprightPhone uprightPhone = new UprightPhone(apple);

        uprightPhone.open();
        uprightPhone.call();
        uprightPhone.close();
    }
}
