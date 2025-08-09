package package1;

public class Main {
    public static void main(String[] args) {
        Internet proxy = new ProxyInternetConnection();
        Employee employee = new Employee("Mahmoud", 1);
        proxy.grantInternetAccess(employee);
    }
}
