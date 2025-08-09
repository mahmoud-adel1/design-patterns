package package1;

import javax.swing.*;

public class ProxyInternetConnection implements Internet{

    private RealInternetConnection realInternetConnection;

    public ProxyInternetConnection() {
        realInternetConnection = new RealInternetConnection();
    }

    @Override
    public void grantInternetAccess(Employee employee) {
        if (employee.getLevel() > 5) {
            realInternetConnection.grantInternetAccess(employee);
        } else {
            System.out.println("Permission denied");
        }
    }
}
