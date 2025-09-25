package Services;
import Models.User;
import Repositories.UserRepository;

public class UserService {
    private UserRepository _userRepository = null;

    public UserService(UserRepository userRepository) {
        this._userRepository = userRepository;
    }

    public void create(User user) {
        System.out.println("hello, this is UserService create method");
        _userRepository.create(user);
    }
}
