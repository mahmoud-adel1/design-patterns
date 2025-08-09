package package1;

public class RealInternetConnection implements Internet{

    @Override
    public void grantInternetAccess(Employee employee) {
        System.out.println("Granted internet permission for " + employee.getName());
    }
}
