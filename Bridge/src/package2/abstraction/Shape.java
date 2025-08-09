package package2.abstraction;

import package2.implementor.Color;

public abstract class Shape {
    private final Color BridgeColor;

    public Shape(Color bridgeColor) {
        BridgeColor = bridgeColor;
    }

    public Color getBridgeColor() {
        return BridgeColor;
    }

    public abstract void draw();
}
