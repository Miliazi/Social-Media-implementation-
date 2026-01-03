import java.util.ArrayList;
import java.util.UUID;

public class UserRepository {
    private ArrayList<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }
    public User findByUsername(String name) {
        for (User user : users) {
            if (user.getUsername().equals(name)) {
                return user;
            }
        }
        return null;
    }

    public User findByDisplayName(String displayName) {
        for (User user : users) {
            if (user.getDisplayName().equals(displayName)) {
                return user;
            }
        }
        return null;
    }

    public void delete(User user) {
        users.remove(user);
    }

    public ArrayList<User> getUsers() {
        return new ArrayList<>(users);
    }
}
