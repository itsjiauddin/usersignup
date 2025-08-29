import java.util.Scanner;

import model.User;
import service.UserService;

public class App {
    public static void main(String[] args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {
            UserService userService = new UserService();

            System.out.println("Enter email");
            String email = scanner.nextLine();
            System.out.println("Enter Password");
            String password = scanner.nextLine();

            User user = new User(email, password);

            if (userService.setUser(user)) {
                System.out.println("Signup success");
            } else {
                System.out.println("Signup fail");
            }
        }
    }
}
