import java.util.ArrayList;

public class Chat {
    ArrayList<Message> messages;
    String chatID;
    ChatType chatType;//A private chat is group chat with two participants.
    ArrayList<Participant> participants;
    String chatName;
}
