package package2;

import java.util.ArrayList;
import java.util.List;

public class ChatRoomImpl implements ChatRoom{
    private List<User> users;

    public ChatRoomImpl() {
        users = new ArrayList<>();
    }

    @Override
    public void sendMessage(String message, User user) {
        for (User user1 : users) {
            if (user1 != user) {
                user1.receiveMessage(message, user);
            }
        }
    }

    @Override
    public void addUser(User user) {
        users.add(user);
    }
}
