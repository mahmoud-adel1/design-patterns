package package2;

public class ProductSelectedState implements VendingMachineState{

    @Override
    public void handleRequest() {
        System.out.println("Product Selected State: Processing payment");
    }
}
