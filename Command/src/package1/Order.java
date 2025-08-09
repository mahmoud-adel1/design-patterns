package package1;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Order {
    private int id;
    private List<OrderLine> lines;
    private static Random random = new Random();

    public Order() {
        this.id = random.nextInt(100,1000);
        this.lines = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<OrderLine> getLines() {
        return lines;
    }

    public void setLines(List<OrderLine> lines) {
        this.lines = lines;
    }

    public static Random getRandom() {
        return random;
    }

    public static void setRandom(Random random) {
        Order.random = random;
    }

    public void addProduct(Product product, int quantity) {
        OrderLine orderLine = new OrderLine(product.getId(), product.getUnitPrice(), quantity);
        lines.add(orderLine);
        System.out.println("Product `" + product.getName() + "` added, order now contains " + lines.size() + " products");

    }
}
