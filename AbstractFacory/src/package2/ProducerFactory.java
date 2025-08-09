package package2;

public class ProducerFactory {
    public static GUIFactory getFactory(OS os) {
        return switch (os) {
            case LINUX -> new LinuxFactory();
            case MAC -> new MacFactory();
            default -> new WindowsFactory();
        };

    }
}
