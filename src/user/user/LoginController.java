package user;

public class LoginController {

    private final AuthService auth = new AuthService();

    public boolean login(String email, String password) {
        return auth.login(email, password);
    }
}
