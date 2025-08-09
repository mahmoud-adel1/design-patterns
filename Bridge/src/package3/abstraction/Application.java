package package3.abstraction;

import package3.implementor.OperatingSystem;

public abstract class Application {
    private OperatingSystem operatingSystemBridge;

    public Application(OperatingSystem operatingSystemBridge) {
        this.operatingSystemBridge = operatingSystemBridge;
    }

    public OperatingSystem getOperatingSystemBridge() {
        return operatingSystemBridge;
    }

    public abstract void run();
}
