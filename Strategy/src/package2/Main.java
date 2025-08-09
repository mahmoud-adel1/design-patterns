package package2;

public class Main {
    public static void main(String[] args) {
        ShippingContext context = new ShippingContext();

        context.setShippingStrategy(new AirShipping());
        System.out.println("Air Shipping Cost: " + context.calculateCost(10));

        context.setShippingStrategy(new LandShipping());
        System.out.println("Land Shipping Cost: " + context.calculateCost(10));

        context.setShippingStrategy(new SeaShipping());
        System.out.println("Sea Shipping Cost: " + context.calculateCost(10));


    }
}
