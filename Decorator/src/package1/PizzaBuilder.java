package package1;

public class PizzaBuilder {

    private Pizza pizza;

    public PizzaBuilder() {
        this.pizza = new PlainPizza();
    }

    public PizzaBuilder addMushroom() {
        this.pizza = new MushroomDecorator(pizza);
        return this;
    }

    public PizzaBuilder addCheese() {
        this.pizza = new CheeseDecorator(pizza);
        return this;
    }

    public PizzaBuilder addOlive() {
        this.pizza = new OliveDecorator(pizza);
        return this;
    }

    public PizzaBuilder addPepperoni() {
        this.pizza = new PepperoniDecorator(pizza);
        return this;
    }

    public Pizza build() {
        return pizza;
    }

}
