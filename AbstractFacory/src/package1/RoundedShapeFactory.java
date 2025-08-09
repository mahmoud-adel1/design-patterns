package package1;

public class RoundedShapeFactory implements Factory{

    @Override
    public Shape getSquare() {
        return new RoundedSquare();
    }

    @Override
    public Shape getRectangle() {
        return new RoundedRectangle();
    }
}
