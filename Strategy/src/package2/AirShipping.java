package package2;

public class AirShipping implements ShippingStrategy{

    @Override
    public double calculateShippingCost(double weight) {
        return weight * 10;
    }
}
