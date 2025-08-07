package com.topedu.Flyweight;


/**
 *  Integer cache contains values ranging from -128 to 127
 */
public class FlyweightDemo {
    public static void main(String[] args) {
        Integer x = Integer.valueOf(88);
        Integer y = new Integer(88);
        Integer z = Integer.valueOf(88);
        Integer w = new Integer(88);

        System.out.println(x.equals(y));
        System.out.println(x == y);
        System.out.println(x == z); // ???
        System.out.println(w == x);
        System.out.println(w == y);

        Integer x1 = Integer.valueOf(222);
        Integer y1 = Integer.valueOf(222);

        System.out.println("x1 == y1 ?  " + (x1 == y1));
    }
}
