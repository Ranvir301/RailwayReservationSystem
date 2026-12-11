package common;
public class SessionManager {

    private static int userId;
    private static String userName;
    private static String role;

    private static boolean loggedIn = false;

    
    public static void startSession(
            int id, String name, String userRole) {

        userId = id;
        userName = name;
        role = userRole;

        loggedIn = true;
    }

    
    public static void endSession() {

        userId = 0;
        userName = null;
        role = null;

        loggedIn = false;
    }

    
    public static boolean isLoggedIn() {

        return loggedIn;
    }

    
    public static boolean isAdmin() {

        return loggedIn && "ADMIN".equalsIgnoreCase(role);
    }

    
    public static int getUserId() {

        return userId;
    }

    
    public static String getUserName() {

        return userName;
    }

   
    public static String getRole() {

        return role;
    }
}
