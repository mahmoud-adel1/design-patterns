package package3;

import java.util.List;

public class SendMoneyToAllCommand implements Command{
    private List<Receiver> receiverList;

    public SendMoneyToAllCommand(List<Receiver> receiverList) {
        this.receiverList = receiverList;
    }


    @Override
    public void execute() {
        receiverList.forEach(receiver -> receiver.sendMoney(500));
    }
}
