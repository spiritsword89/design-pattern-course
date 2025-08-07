package com.topedu.OpenClose;

/**
 * Obey the open/close principle
 * The Abstract Class determines what the shape will be
 * The graphic generator does not concern what kind of shape being passed into it.
 * To extend the function, we can just create more classes that extend from Abstract class NewShape
 * // We do not need to modify the code in NewGraphicGenerator
 */
public class Demo2 {
    public static void main(String[] args) {
        NewGraphicGenerator newGraphicGenerator = new NewGraphicGenerator();

        NewCircle newCircle = new NewCircle();
        NewRectangle newRectangle = new NewRectangle();

        newGraphicGenerator.draw(newCircle);
        newGraphicGenerator.draw(newRectangle);
    }
}

abstract class NewShape {
    int type;
    public abstract void draw();
}

class NewCircle extends NewShape {
    public NewCircle() {
        super.type = 1;
    }

    @Override
    public void draw() {
        System.out.println("This is Circle");
    }
}

class NewRectangle extends NewShape {
    public NewRectangle() {
        super.type = 2;
    }

    @Override
    public void draw() {
        System.out.println("This is Rectangle");
    }
}


class NewGraphicGenerator {
    public void draw(NewShape shape) {
        shape.draw();
    }
}