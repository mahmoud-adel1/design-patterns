package package1;

public class ShapeFactory implements Factory{

    @Override
    public Shape getSquare() {
        return new Square();
    }

    @Override
    public Shape getRectangle() {
        return new Rectangle();
    }
}
