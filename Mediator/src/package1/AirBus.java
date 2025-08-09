package package1;

public class AirBus implements AirCraft{

    private AirPortTower airPortTower;

    public AirBus(AirPortTower airPortTower) {
        this.airPortTower = airPortTower;
        this.airPortTower.registerCraft(this);
    }


    @Override
    public void notify(String message) {
        System.out.println(message + " --> AirBus");
    }

    @Override
    public void requestLanding() {
        airPortTower.requestLanding(this);
    }

    @Override
    public void notifySuccess() {
        airPortTower.notifySuccess();
    }
}
