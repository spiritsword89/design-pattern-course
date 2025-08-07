package com.topedu.Interpreter;

import java.util.HashMap;

public class InterpreterClient {
    public static void main(String[] args) {
        Calculator calculator = new Calculator("a+b+c+d+f+g+h");

        HashMap<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        map.put("c", 3);
        map.put("d", 4);
        map.put("f", 5);
        map.put("g", 6);
        map.put("h", 7);
        int result = calculator.run(map);

        System.out.println("Result: " + result);
    }
}
