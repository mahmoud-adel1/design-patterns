package package2;

public class RealService implements Service{

    @Override
    public void request() {
        System.out.println("Real service is processing the request");
    }
}
