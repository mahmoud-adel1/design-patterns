package package2.abstraction;

import package2.implementor.Color;

public class Circle extends Shape{

    private int radius;

    public Circle(int radius, Color bridgeColor) {
        super(bridgeColor);
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.print("Drawing Circle with radius " + radius + " and ");
        this.getBridgeColor().applyingColor();
        System.out.println();

    }
}
