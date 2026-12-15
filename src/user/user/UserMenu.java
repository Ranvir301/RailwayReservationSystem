package user;

import booking.BookingMenu;
import common.InputHelper;
import common.SessionManager;
import train.FoodMenu;
import train.TrainMenu;

public class UserMenu {

    public static void start() {
        AuthService auth = new AuthService();
        while (!SessionManager.isLoggedIn()) {
            System.out.println("1. Register\n
                                2. Login\n
                                3. Back");

            int c = InputHelper.readInt("Choose: ");
            if (c == 1) {
                String n = InputHelper.readLine("Name: "), e = InputHelper.readLine("Email: "), p = InputHelper.readLine("Password: "), ph = InputHelper.readLine("Phone: ");
                System.out.println(auth.register(n, e, p, ph) ? "Registration successful." : "Registration failed.");
            } else if (c == 2) {
                String e = InputHelper.readLine("Email: "), p = InputHelper.readLine("Password: ");
                System.out.println(auth.login(e, p) ? "Login successful." : "Invalid credentials.");
            } else {
                return;
        
            }}


            
        while (SessionManager.isLoggedIn()) {
            System.out.println("\nWelcome, " + SessionManager.getUserName());
            System.out.println("1. View/Search trains\n2. Book/Cancel/View bookings\n3. Order food\n4. Logout");
            int c = InputHelper.readInt("Choose: ");
            if (c == 1) {
                TrainMenu.show(); 
            }else if (c == 2) {
                BookingMenu.show(); 
            }else if (c == 3) {
                FoodMenu.show(); 
            }else if (c == 4) {
                SessionManager.endSession(); 
            }else {
                System.out.println("Invalid choice.");
        
            }}
    }
}
