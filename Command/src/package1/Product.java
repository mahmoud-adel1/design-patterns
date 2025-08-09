package package1;

public class Product {
    private int id;
    private String name;
    private double unitPrice;
    private int stockBalance;

    public Product(int id, String name, double unitPrice, int stockBalance) {
        this.id = id;
        this.name = name;
        this.unitPrice = unitPrice;
        this.stockBalance = stockBalance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getStockBalance() {
        return stockBalance;
    }

    public void setStockBalance(int stockBalance) {
        this.stockBalance = stockBalance;
    }

    public void addStock(int quantity) {
        stockBalance += quantity;
        System.out.println("Product `" + name + "` stock changed to " + stockBalance);
    }

}
