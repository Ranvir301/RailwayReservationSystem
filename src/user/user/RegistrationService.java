
package user;

public class RegistrationService {

    private final AuthService auth = new AuthService();

    public boolean register(String name, String email,
                            String password, String phone) {

        return auth.register(name, email, password, phone);
    }
}

