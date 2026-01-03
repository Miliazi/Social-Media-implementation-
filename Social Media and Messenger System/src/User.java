import java.util.ArrayList;
import java.util.UUID;

public class User {

    public User(String displayName, String username, String password, String email, Access access) {
        this.displayName = displayName;
        this.username = username;
        this.password = password;
        this.email = email;
        this.userAccess = access;
    }

    private String displayName;
    private String username;
    private String password;
    private String email;
    String bio;

    private ArrayList<User> followers = new ArrayList<>();
    private ArrayList<User> following =  new ArrayList<>();
    private ArrayList<Participant> participants = new ArrayList<>();
    private ArrayList<Post> posts = new ArrayList<>();

    PrivacySetting accountType;
    Access userAccess;

    public String getUsername() {
        return username;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getPassword() {
        return password;
    }

    public Access getUserAccess() {
        return userAccess;
    }
}
