package package2;

public class Main {

    public static void main(String[] args) {
        GUIFactory factory = ProducerFactory.getFactory(OS.MAC);
        Application application = new Application(factory);
        application.render();
    }
}
