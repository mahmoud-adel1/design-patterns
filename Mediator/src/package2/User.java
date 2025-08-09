package package2;

public interface User {
    void sendMessage(String message);
    void receiveMessage(String message, User sender);

    String getName();
}
