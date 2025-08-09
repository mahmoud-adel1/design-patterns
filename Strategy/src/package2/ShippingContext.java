package package2;

public class ShippingContext {
    private ShippingStrategy shippingStrategy;

    public void setShippingStrategy(ShippingStrategy shippingStrategy) {
        this.shippingStrategy = shippingStrategy;
    }

    public double calculateCost(double weight) {
        return shippingStrategy.calculateShippingCost(weight);
    }
}
