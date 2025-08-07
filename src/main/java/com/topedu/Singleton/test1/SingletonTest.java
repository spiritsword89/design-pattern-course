package com.topedu.Singleton.test1;

import java.util.List;
import java.util.Map;

public class SingletonTest {
    public static void main(String[] args) {
        Singleton instance1 = Singleton.getInstance();
        Singleton instance2 = Singleton.getInstance();

        System.out.println(instance1 == instance2);
        System.out.println(instance1.hashCode() == instance2.hashCode());
    }
}

// Singleton: Eager Load
// 1. Make the constructor private
// 2. Create an instance of Singleton Class as a static variable
// 3. provide a static public method to return t he instance created in step 2.
class Singleton {
    private static final Singleton INSTANCE = new Singleton();

    private Singleton() {

    }

    public static Singleton getInstance() {
        return INSTANCE;
    }
}


class NetworkService {

}

class QueryService {
    // main task of this class is to grab data from a given url by sending http request
    // 100 methods: inside each method, we have to use the NetworkManager class.
    // In each method, we have to create an instance of NetworkManager

}

class NetworkManager {

//    public List<Object> get(String url, Map<String, String> params) {
//
//    }
//
//    public List<Object> post(String url, Map<String, String> param) {
//
//    }
}