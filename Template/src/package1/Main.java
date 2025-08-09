package package1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Making Tea");
        BeverageMaker teaMaker = new TeaMaker();
        teaMaker.makeBeverage();

        System.out.println("\n\nMaking Coffee");
        BeverageMaker coffeeMaker = new CoffeeMaker();
        coffeeMaker.makeBeverage();
    }
}
