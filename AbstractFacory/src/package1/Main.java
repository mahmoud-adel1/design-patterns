package package1;

public class Main {

    public static void main(String[] args) {
        ProducerFactory producerFactory = new ProduceFactory();
        Factory factory = producerFactory.getFactory(false);
        Shape square = factory.getSquare();
        Shape rectangle = factory.getRectangle();
        square.draw();
        rectangle.draw();
    }
}