package package2;

public class UserImpl implements User{

    private String name;
    private ChatRoom chatRoom;

    public UserImpl(String name, ChatRoom chatRoom) {
        this.name = name;
        this.chatRoom = chatRoom;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void sendMessage(String message) {
        System.out.println(name + ": Sending Message : " + message);
        chatRoom.sendMessage(message, this);
    }

    @Override
    public void receiveMessage(String message, User sender) {
        System.out.println(name + " : Receiving Message : " + message + " : The Sender is : " + sender.getName());
    }
}
