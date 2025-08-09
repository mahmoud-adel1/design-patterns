package package3;

public class Receiver {
    private int id;

    private double money;

    public Receiver(int id) {
        this.id = id;
        money = 0;
    }

    public void sendMoney(double amount) {
        money += amount;
        System.out.println("Receiver " + id + ": Total money = " + money);
    }
}
