package package2;

public class ProxyService implements Service{

    private RealService realService;
    private boolean hasAccess;

    public ProxyService(boolean hasAccess) {
        this.hasAccess = hasAccess;
    }

    @Override
    public void request() {
        if (hasAccess) {
            if (realService == null) {
                realService = new RealService();
            }
            realService.request();
        } else {
            System.out.println("Access Denied: You don't have permission.");
        }
    }
}
