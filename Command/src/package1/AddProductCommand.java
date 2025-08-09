package package1;

public class AddProductCommand implements Command{

    private Order order;
    private Product product;
    private int quantity;

    public AddProductCommand(Order order, Product product, int quantity) {
        this.order = order;
        this.product = product;
        this.quantity = quantity;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    @Override
    public void execute() {
        order.addProduct(product, quantity);
    }
}
