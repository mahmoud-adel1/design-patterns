package package1;

public class OnState implements State{

    @Override
    public void handleRequest() {
        System.out.println("The system is already ON");
    }
}
