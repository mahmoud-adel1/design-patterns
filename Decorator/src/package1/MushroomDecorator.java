package package1;

public class MushroomDecorator extends PizzaDecorator{

    public MushroomDecorator(Pizza decoratedPizza) {
        super(decoratedPizza);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Mushroom";
    }

    @Override
    public Double cost() {
        return super.cost() + 5.0;
    }
}
