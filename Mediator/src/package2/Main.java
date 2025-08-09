package package2;

public class Main {
    public static void main(String[] args) {
        ChatRoom chatRoom = new ChatRoomImpl();
        User user1 = new UserImpl("John", chatRoom);
        User user2 = new UserImpl("Lisa", chatRoom);
        User user3 = new UserImpl("Saurabh", chatRoom);
        User user4 = new UserImpl("David", chatRoom);

        chatRoom.addUser(user1);
        chatRoom.addUser(user2);
        chatRoom.addUser(user3);
        chatRoom.addUser(user4);

        user1.sendMessage("Hi All");

    }
}
