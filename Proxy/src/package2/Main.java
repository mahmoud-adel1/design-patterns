package package2;

public class Main {
    public static void main(String[] args) {
        Service proxyService = new ProxyService(false);
        proxyService.request();
    }
}
