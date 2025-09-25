package Controllers;
import Models.User;
import Services.UserService;

public class UserController {
    private UserService _userService = null;
    public UserController(UserService userService) {
        this._userService = userService;
    }
    
    public void create(User user) {
        _userService.create(user);
    }
}
