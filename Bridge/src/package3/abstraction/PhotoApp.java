package package3.abstraction;

import package3.implementor.OperatingSystem;

public class PhotoApp extends Application{
    private String name;
    public PhotoApp(String name, OperatingSystem operatingSystemBridge) {
        super(operatingSystemBridge);
        this.name = name;
    }

    @Override
    public void run() {
        System.out.print(name + " Photo App is running and " );
        this.getOperatingSystemBridge().doOperation();
        System.out.println();
    }
}
