package package2;

public class CounterTerrorist implements Player{

    private final String TASK;
    private WeaponType weapon;

    public CounterTerrorist() {
        TASK = "DIFFUSE BOMB";
    }

    @Override
    public void assignWeapon(WeaponType weapon) {
        this.weapon = weapon;
    }

    @Override
    public void mission() {
        System.out.println("Counter Terrorist with weapon " + weapon.name() + "| task is " + TASK);
    }
}
