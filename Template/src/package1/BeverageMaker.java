package package1;

public abstract class BeverageMaker {

    public void boilWater() {
        System.out.println("Boiling water");
    }

    public abstract void brew();

    public void pourIntoCup() {
        System.out.println("Pour into cup");
    }

    public abstract void addCondiments();

    public final void makeBeverage() {
        boilWater();
        brew();
        pourIntoCup();
        addCondiments();
    }
}
