package hotel.auth;

import hotel.exception.InvalidLoginException;
import hotel.exception.UnauthorizedException;
import java.util.HashMap;
import java.util.Map;

public class AuthService {
    private Map<String, User> users = new HashMap<>();
    private User currentUser;

    public AuthService() {
        users.put("admin", new User("admin", "admin123"));
        users.put("staff", new User("staff", "1234"));
    }

    public void login(String username, String password) throws InvalidLoginException {
        User u = users.get(username);
        if (u == null || !u.checkPassword(password)) {
            throw new InvalidLoginException();
        }
        currentUser = u;
    }

    public void logout() {
        currentUser = null;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void checkAccess() throws UnauthorizedException {
        if (!isLoggedIn()) {
            throw new UnauthorizedException();
        }
    }
}