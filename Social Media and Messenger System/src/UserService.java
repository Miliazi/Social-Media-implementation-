import java.util.ArrayList;

public class UserService {
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String registerUser(String username, String displayName, String password, String email) {
        User existingUser = userRepository.findByUsername(username);
        if (existingUser == null) {
            userRepository.addUser(new User(displayName, username, password, email, Access.REGULAR));
            return "User Registered Successfully!";
        }
        return "User with the same name exists!";
    }

    public User loginUser(String username, String password) {
        User existingUser = userRepository.findByUsername(username);
        if (existingUser == null) {
            return null;
        }
        else{
            if(existingUser.getPassword().equals(password)){
                return existingUser;
            }
        }
        return null;
    }

    public ArrayList<User> getAllUsers(User requester) {
        if (requester.getUserAccess() != Access.ADMIN) {
            return null; // or throw error
        }
        return userRepository.getUsers();
    }
}
