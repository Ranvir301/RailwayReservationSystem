
package user;

public class UserValidator {

    // Check name
    public static boolean validName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    // Check email format
    public static boolean validEmail(String email) {

        if (email == null) {
            return false;
        }

        return email.trim().matches(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        );
    }

    // Password must contain at least 4 characters
    public static boolean validPassword(String password) {
        return password != null && password.length() >= 4;
    }

    // Indian mobile number: exactly 10 digits
    public static boolean validPhone(String phone) {
        return phone != null && phone.matches("[0-9]{10}");
    }
}
