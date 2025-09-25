package Repositories;
import Models.User;
import Utils.CoreUtils;

public class UserRepository {
    public void create(User user) {
        System.out.println("hello, this is UserRepository display method");
        System.out.println("\nUser name: " + user.name);
        System.out.println("User email: " + user.email);
        System.out.println("User password: " + CoreUtils.hideString(user.password));
    }
}
