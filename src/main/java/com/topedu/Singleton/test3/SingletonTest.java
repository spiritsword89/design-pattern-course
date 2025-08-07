package com.topedu.Singleton.test3;

// Inner static class
public class SingletonTest {

}


class Singleton {
    private Singleton() {

    }

    private static class SingletonHandler {
        private static final Singleton INSTANCE = new Singleton();
    }

    public static Singleton getInstance() {
        return SingletonHandler.INSTANCE;
    }
}