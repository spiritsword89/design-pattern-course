package com.topedu.LiskovSubstitution;

/**
 * Both AA and BB extends from the Common class, so that the check method and the other (20) methods can be inherited by both
 * Now, using Liskov substitution, BB depends on AA by constructor
 * We can call the calc method of AA in BB class instead of overriding it.
 */
public class Demo2 {
    public static void main(String[] args) {
        AA aa = new AA();
        System.out.println("20 + 6 = " + aa.calc(20, 6));

        BB bb = new BB(aa);
        System.out.println("(20 + 6) * 2 = " + bb.sum(20, 6, 2));
    }
}

class Common {
    public void check() {
        System.out.println("checking.....");
    }

    // Suppose there are 20 more methods
}

class AA extends Common {
    public int calc(int a, int b) {
        return a + b;
    }
}

class BB extends Common {

    private AA aa;

    public BB(AA aa) {
        this.aa = aa;
    }

    public void setAa(AA aa) {
        this.aa = aa;
    }

    public int calc(int a, int b) {
        return a - b;
    }

    public int sum(int a, int b, int c) {
        return aa.calc(a, b) * c;
    }
}