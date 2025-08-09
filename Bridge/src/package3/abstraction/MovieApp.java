package package3.abstraction;

import package3.implementor.OperatingSystem;

public class MovieApp extends Application{
    private String name;

    public MovieApp(String name, OperatingSystem operatingSystemBridge) {
        super(operatingSystemBridge);
        this.name = name;
    }

    @Override
    public void run() {
        System.out.print(name + " Movie App is running and ");
        this.getOperatingSystemBridge().doOperation();
        System.out.println();
    }
}
