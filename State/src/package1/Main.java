package package1;

public class Main {
    public static void main(String[] args) {
        Context context = new Context();
        OnState onState = new OnState();
        OffState offState = new OffState();

        context.setState(offState);
        context.handleRequest();

        context.setState(onState);
        context.handleRequest();
    }
}
