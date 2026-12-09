 
public class SessionManager {

    private static int userId;
    private static String userName;
    private static String role;

    private static boolean loggedIn = false;

    // Start user session after successful login
    public static void startSession(
            int id, String name, String userRole) {

        userId = id;
        userName = name;
        role = userRole;

        loggedIn = true;
    }

    // End session after logout
    public static void endSession() {

        userId = 0;
        userName = null;
        role = null;

        loggedIn = false;
    }

    // Check whether a user is logged in
    public static boolean isLoggedIn() {

        return loggedIn;
    }

    // Check whether logged-in user is Admin
    public static boolean isAdmin() {

        return loggedIn && "ADMIN".equalsIgnoreCase(role);
    }

    // Get logged-in user's ID
    public static int getUserId() {

        return userId;
    }

    // Get logged-in user's name
    public static String getUserName() {

        return userName;
    }

    // Get logged-in user's role
    public static String getRole() {

        return role;
    }
}

