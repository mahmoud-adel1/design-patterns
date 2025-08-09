package package1;

public class Boeing implements AirCraft{

    private AirPortTower airPortTower;

    public Boeing(AirPortTower airPortTower) {
        this.airPortTower = airPortTower;
        this.airPortTower.registerCraft(this);
    }


    @Override
    public void notify(String message) {
        System.out.println(message + " --> Boeing");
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
