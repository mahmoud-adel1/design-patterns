package package1;

public abstract class PizzaDecorator implements Pizza{

    private Pizza decoratedPizza;

    public PizzaDecorator(Pizza decoratedPizza) {
        this.decoratedPizza = decoratedPizza;
    }

    @Override
    public String getDescription() {
        return decoratedPizza.getDescription();
    }

    @Override
    public Double cost() {
        return decoratedPizza.cost();
    }
}
