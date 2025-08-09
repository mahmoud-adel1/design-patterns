package package1;

public class AreaCalculator implements Visitor{
    @Override
    public void visit(Circle circle) {
        double area = Math.PI * Math.pow(circle.getRadius(),2);
        area = (double) Math.round(area * 100) /100;
        System.out.println("Area of the circle: " + area);
    }

    @Override
    public void visit(Square square) {
        double area = square.getSide() * 2;
        System.out.println("Area of the square: " + area);
    }

    @Override
    public void visit(Rectangle rectangle) {
        double area = rectangle.getWidth() * rectangle.getHeight();
        System.out.println("Area of the rectangle: " + area);
    }

    @Override
    public void visit(Triangle triangle) {
        double area = 0.5 * (triangle.getBase() * triangle.getHeight());
        System.out.println("Area of the triangle: " + area);
    }
}
