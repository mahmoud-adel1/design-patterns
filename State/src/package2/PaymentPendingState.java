package package2;

public class PaymentPendingState implements VendingMachineState{

    @Override
    public void handleRequest() {
        System.out.println("Payment Pending State: Dispensing product.");
    }
}
