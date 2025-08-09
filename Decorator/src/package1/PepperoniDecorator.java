package package1;

public class PepperoniDecorator extends PizzaDecorator{

    public PepperoniDecorator(Pizza decoratedPizza) {
        super(decoratedPizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Pepperoni";
    }

    @Override
    public Double cost() {
        return super.cost() + 20.0;
    }
}
