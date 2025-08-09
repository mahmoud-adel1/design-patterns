package package2;

public class SeaShipping implements ShippingStrategy{

    @Override
    public double calculateShippingCost(double weight) {
        return weight * 2;
    }
}
