
package user;

import common.SessionManager;

public class AuthService {

    private final UserDAO dao = new UserDAO();

    // Registration
    public boolean register(String name, String email,
                            String password, String phone) {

        if (!UserValidator.validName(name)) {
            System.out.println("Invalid name. Name cannot be empty.");
            return false;
        }

        if (!UserValidator.validEmail(email)) {
            System.out.println("Invalid email address. Enter a valid email.");
            return false;
        }

        if (!UserValidator.validPassword(password)) {
            System.out.println("Password must contain at least 4 characters.");
            return false;
        }

        if (!UserValidator.validPhone(phone)) {
            System.out.println("Invalid phone number. Enter exactly 10 digits.");
            return false;
        }

        return dao.register(
            name.trim(),
            email.trim(),
            password,
            phone
        );
    }

    // Login
    public boolean login(String email, String password) {

        if (email == null || email.trim().isEmpty()) {
            System.out.println("Email cannot be empty.");
            return false;
        }

        if (password == null || password.trim().isEmpty()) {
            System.out.println("Password cannot be empty.");
            return false;
        }

        if (!UserValidator.validEmail(email)) {
            System.out.println("Invalid email format.");
            return false;
        }

        User u = dao.login(email.trim(), password);

        if (u == null) {
            System.out.println("Invalid email or password.");
            return false;
        }

        SessionManager.startSession(
            u.getUserId(),
            u.getName(),
            u.getRole()
        );

        
        return true;
    }
}

