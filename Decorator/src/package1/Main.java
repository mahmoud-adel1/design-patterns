package package1;

public class Main {
    public static void main(String[] args) {

//        Pizza pizza = new PlainPizza();
//        System.out.println(pizza.getDescription() + " " + pizza.cost());
//
//        pizza = new CheeseDecorator(pizza);
//        System.out.println(pizza.getDescription() + " " + pizza.cost());
//
//        pizza = new PepperoniDecorator(pizza);
//        System.out.println(pizza.getDescription() + " " + pizza.cost());

        Pizza pizza = new PizzaBuilder()
                .addMushroom()
                .addCheese()
                .addOlive()
                .addPepperoni()
                .build();

        System.out.println(pizza.getDescription() + ": " + pizza.cost());


    }
}
