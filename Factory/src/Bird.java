public class Bird implements Enemy{

    private String name;
    private int damage;
    private int health;

    public Bird() {
        this("Bird", 5, 50);
    }

    public Bird(String name, int damage, int health) {
        this.name = name;
        this.damage = damage;
        this.health = health;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getDamage() {
        return damage;
    }

    @Override
    public int getHealth() {
        return health;
    }

    @Override
    public void showUp() {
        System.out.printf("[%s] is showing up, Damage is [%d], Health is [%d]%n", name, damage, health);
    }
}
