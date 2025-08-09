package package2.abstraction;

import package2.implementor.Color;

public class Rectangle extends Shape{

    private int width;
    private int height;

    public Rectangle(int width, int height, Color bridgeColor) {
        super(bridgeColor);
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.print("Drawing Rectangle with width " + width + " and height " + height + "and ");
        this.getBridgeColor().applyingColor();
        System.out.println();

    }
}
