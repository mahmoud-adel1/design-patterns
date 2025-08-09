package package2;

public class Terrorist implements Player{

    private final String TASK;
    private WeaponType weapon;

    public Terrorist() {
        TASK = "PLANT A  BOMB";
    }



    @Override
    public void assignWeapon(WeaponType weapon) {
        this.weapon = weapon;
    }

    @Override
    public void mission() {
        System.out.println("Terrorist with weapon " + weapon.name() + "| task is " + TASK);
    }
}
