package package1;

public class OffState implements State{

    @Override
    public void handleRequest() {
        System.out.println("The system is OFF. Turning ON...");
    }
}
