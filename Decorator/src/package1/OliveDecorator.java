package package1;

public class OliveDecorator extends PizzaDecorator{

    public OliveDecorator(Pizza decoratedPizza) {
        super(decoratedPizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Olive";
    }

    @Override
    public Double cost() {
        return super.cost() + 15.0;
    }
}
