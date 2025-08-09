package package1;

public class AddStockCommand implements Command{

    private Product product;
    private int quantity;

    public AddStockCommand(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    @Override
    public void execute() {
        product.addStock(quantity);
    }
}
