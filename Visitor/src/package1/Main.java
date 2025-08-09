package package1;

public class Main {
    public static void main(String[] args) {
        AreaCalculator areaCalculator = new AreaCalculator();
        Circle circle = new Circle(5);
        Square square = new Square(5);
        Rectangle rectangle = new Rectangle(4,6);
        Triangle triangle = new Triangle(3,6);

        Visitable[] visitables = {circle, square, rectangle, triangle};
        for (int i = 0; i < visitables.length; i++) {
            visitables[i].accept(areaCalculator);
        }
    }
}
