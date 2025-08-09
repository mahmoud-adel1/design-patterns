package package2;

public class OutOfStockState implements VendingMachineState{

    @Override
    public void handleRequest() {
        System.out.println("Out Of Stock State: Product unavailable. Please select another product.");
    }
}
