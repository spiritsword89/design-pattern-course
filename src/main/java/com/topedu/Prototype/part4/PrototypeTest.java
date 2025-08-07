package com.topedu.Prototype.part4;

public class PrototypeTest {
    public static void main(String[] args) throws CloneNotSupportedException {
        MyConfig myConfig = new MyConfig("My Config");
        myConfig.myDeepCloneConfig = new MyDeepCloneConfig("Susu", "Vovo");

        MyConfig clone = (MyConfig) myConfig.clone();
        MyConfig clone2 = (MyConfig) myConfig.clone();
        MyConfig clone3 = (MyConfig) myConfig.clone();
        MyConfig clone4 = (MyConfig) myConfig.clone();

        System.out.println(clone);
        System.out.println(clone2);
        System.out.println(clone3);
        System.out.println(clone4);

    }
}
