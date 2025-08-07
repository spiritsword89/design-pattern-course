package com.topedu.OpenClose;

// This demo violated the Open/Close Principle
// If we have more shapes to be done, then we have to modify the code in GraphicGenerator to handle any new shape.
public class Demo1 {
    public static void main(String[] args) {
        GraphicGenerator graphicGenerator = new GraphicGenerator();
        Circle circle = new Circle();
        Rectangle rectangle = new Rectangle();

        graphicGenerator.draw(circle);
        graphicGenerator.draw(rectangle);
    }
}

class Shape {
    int type;
}

class Circle extends Shape {
    public Circle() {
        super.type = 1;
    }
}

class Rectangle extends Shape {
    public Rectangle() {
        super.type = 2;
    }
}


class GraphicGenerator {
    public void draw(Shape shape) {
        if(shape.type == 1) {
            drawCircle();
        } else if (shape.type == 2) {
            drawRectangle();
        }
    }

    public void drawCircle() {
        System.out.println("This is Circle");
    }

    public void drawRectangle() {
        System.out.println("This is Rectangle");
    }
}