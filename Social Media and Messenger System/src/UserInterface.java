import java.util.Scanner;

public class UserInterface {
    private UserService userService;
    private Scanner scanner;
    public UserInterface(UserService userService) {
        this.userService = userService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("1. Sign Up");
            System.out.println("2. Log in");
            System.out.println("3. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            switch (choice) {
                case 1:
                    SignUp();
                    break;
                case 2:
                    LogIn();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
    public void SignUp() {
        System.out.print("Enter Your Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter Your Password: ");
        String password = scanner.nextLine();
        System.out.print("Enter Your Display Name: ");
        String displayName = scanner.nextLine();
        System.out.print("Enter Your Email Address: ");
        String emailAddress = scanner.nextLine();
        String msg = userService.registerUser(username, displayName, password, emailAddress);
        System.out.println(msg);
    }
    public void LogIn() {
        System.out.print("Enter Username (or 0 to cancel): ");
        String username = scanner.nextLine();
        if (username.equals("0")) {
            return;   // go back to start menu
        }
        System.out.print("Enter Password (or 0 to cancel): ");
        String password = scanner.nextLine();
        if (password.equals("0")) {
            return;   // go back to start menu
        }
        User user = userService.loginUser(username, password);
        if (user == null) {
            System.out.println("Login failed");
        } else {
            System.out.println("Welcome " + user.getDisplayName());
            if(user.getUserAccess() == Access.REGULAR)  RegularMenu(user);
            else    AdminMenu(user);
        }
    }

    public void RegularMenu(User user) {
        System.out.println("Welcome " + user.getDisplayName() + "(REGULAR)");
        System.out.println("1. View Followers");
    }

    public void AdminMenu(User user) {}
}
