import Controllers.UserController;
import Models.User;
import Repositories.UserRepository;
import Services.UserService;
import java.util.*;

public class Program {
    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            UserController userController = new UserController(new UserService(new UserRepository()));

            System.out.println("Input User Information:");
            User user = new User();
            System.out.print("Enter your name: ");
            user.name = scanner.nextLine();

            System.out.print("Enter your email: ");
            user.email = scanner.nextLine();

            System.out.print("Enter your password: ");
            user.password = scanner.nextLine();
            userController.create(user);
            System.out.println("Welcome to Rent Management System");
            scanner.close();
        } catch (Exception e) {
            System.out.println("Something went wrong");
            System.out.println("Error: " + e.getMessage());
        }
    }
}
