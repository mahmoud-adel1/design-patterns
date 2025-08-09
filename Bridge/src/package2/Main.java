package package2;

import package2.abstraction.Circle;
import package2.abstraction.Shape;
import package2.implementor.RedColor;

public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5, new RedColor());
        circle.draw();
    }
}
