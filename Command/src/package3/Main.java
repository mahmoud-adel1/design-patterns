package package3;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Invoker osama = new Invoker();
        Receiver ali = new Receiver(1);
        SendMoneyCommand sendMoneyCommand = new SendMoneyCommand(ali);
        osama.execute(sendMoneyCommand);

        Receiver mohsen = new Receiver(2);
        Receiver ibrahim = new Receiver(3);
        SendMoneyToAllCommand sendMoneyToAllCommand =
                new SendMoneyToAllCommand(Arrays.asList(ali, mohsen, ibrahim));

        osama.execute(sendMoneyToAllCommand);

    }
}
