package package1;

import java.util.ArrayList;
import java.util.List;

public class NozhaTower implements AirPortTower{

    private String towerName;
    private List<AirCraft> registeredAirCrafts;
    private boolean isTerminalEmpty;

    public NozhaTower(String towerName) {
        this.towerName = towerName;
        registeredAirCrafts = new ArrayList<>();
        isTerminalEmpty = true;
    }

    @Override
    public void registerCraft(AirCraft airCraft) {
        registeredAirCrafts.add(airCraft);
        System.out.println(towerName + " : Register success --> " + airCraft.getClass().getSimpleName());
    }

    @Override
    public void requestLanding(AirCraft airCraft) {
        if (!isTerminalEmpty) {
            airCraft.notify(towerName + " : the terminal is busy, please wait");
        } else {
            isTerminalEmpty = false;
            airCraft.notify(towerName + " : Ok you can land");
            registeredAirCrafts.forEach(airCraft1 -> {
                if (airCraft1 != airCraft) {
                    System.out.println(towerName + " : An aircraft will land soon --> " + airCraft1.getClass().getSimpleName());
                }
            });
        }
    }

    @Override
    public void notifySuccess() {
        isTerminalEmpty = true;
        registeredAirCrafts.forEach(airCraft -> {
            airCraft.notify(towerName + " : the terminal is empty now --> " + airCraft.getClass().getSimpleName());
        });
    }
}
