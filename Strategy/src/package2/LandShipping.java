package package2;

public class LandShipping implements ShippingStrategy{

    @Override
    public double calculateShippingCost(double weight) {
        return weight * 5;
    }
}
