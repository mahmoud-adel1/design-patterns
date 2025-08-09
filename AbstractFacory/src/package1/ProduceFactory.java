package package1;

public class ProduceFactory implements ProducerFactory{


    @Override
    public Factory getFactory(boolean isRounded) {
        if (isRounded) {
            return new RoundedShapeFactory();
        } else {
            return new ShapeFactory();
        }
    }
}
