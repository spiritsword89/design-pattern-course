package com.topedu.Singleton.test2;

public class SingletonTest {
}


// Lazy load
class Singleton {
    private static Singleton INSTANCE;

    private Singleton() {

    }

    //When Thread A comes
    //When Thread B comes
    public static Singleton getInstance() {
        // Thread A
        // Thread B
        if(INSTANCE == null) {
            //Thread A
            //Thread B
            synchronized (Singleton.class) {
                // Thread A
                if (INSTANCE == null) {
                    // Thread A
                    INSTANCE = new Singleton();
                }

            }
        }
        return INSTANCE;
    }
}