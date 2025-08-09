package package1;

public class VP extends Handler{

    @Override
    public void handleRequest(Request request) {
        if (request.getType() == RequestType.PURCHASE == request.getAmount() < 1500) {
            System.out.println("VP can approve budget < 1500");
        } else {
            nextHandler.handleRequest(request);
        }
    }
}
