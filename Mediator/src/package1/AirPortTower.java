package package1;

public interface AirPortTower {
    void registerCraft(AirCraft airCraft);
    void requestLanding(AirCraft airCraft);
    void notifySuccess();
}
