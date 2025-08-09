package package1;

public class Context {
    private State state;

    public void setState(State state) {
        this.state = state;
        System.out.println("State changed to: " + state.getClass().getSimpleName());
    }

    public void handleRequest() {
        state.handleRequest();
    }
}
