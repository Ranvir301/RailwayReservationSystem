
package booking;

import common.InputHelper;
import common.SessionManager;
import java.sql.Date;
import java.sql.SQLException;
import train.FoodMenu;
import user.UserValidator;

public class BookingMenu {

    public static void show() {

        if (!SessionManager.isLoggedIn()) {
            System.out.println("Please log in first.");
            return;
        }

        BookingService s = new BookingService();

        System.out.println("\n1. Book ticket");
        System.out.println("2. Cancel ticket");
        System.out.println("3. Booking history");

        int c = InputHelper.readInt("Choose: ");

        if (c == 1) {

            int train = InputHelper.readInt("Train ID: ");

            System.out.println("1. Book for myself");
            System.out.println("2. Book for someone else");

            int choice = InputHelper.readInt("Choose passenger type: ");

            Passenger passenger = null;

            if (choice == 1) {

                try {
                    PassengerDAO dao = new PassengerDAO();

                    passenger = dao.getUserDetails(
                        SessionManager.getUserId()
                    );

                    if (passenger == null) {
                        System.out.println("User details not found.");
                        return;
                    }

                    System.out.println("Passenger name: " +
                        passenger.getName());

                    System.out.println("Phone: " +
                        passenger.getPhone());

                    int age = InputHelper.readInt("Age: ");

                    if (age <= 0 || age > 120) {
                        System.out.println("Invalid age.");
                        return;
                    }

                    String gender = InputHelper.readLine("Gender: ");

                    if (gender == null || gender.trim().isEmpty()) {
                        System.out.println("Gender cannot be empty.");
                        return;
                    }

                    passenger = new Passenger(
                        passenger.getName(),
                        age,
                        gender.trim(),
                        passenger.getPhone()
                    );

                } catch (SQLException e) {
                    System.out.println(
                        "Unable to fetch user details from database."
                    );
                    return;
                }

            } else if (choice == 2) {

                String name = InputHelper.readLine("Passenger name: ");

                if (!UserValidator.validName(name)) {
                    System.out.println("Invalid passenger name.");
                    return;
                }

                int age = InputHelper.readInt("Age: ");

                if (age <= 0 || age > 120) {
                    System.out.println("Invalid age.");
                    return;
                }

                String gender = InputHelper.readLine("Gender: ");

                if (gender == null || gender.trim().isEmpty()) {
                    System.out.println("Gender cannot be empty.");
                    return;
                }

                String phone = InputHelper.readLine("Phone: ");

                if (!UserValidator.validPhone(phone)) {
                    System.out.println(
                        "Invalid phone number. Enter exactly 10 digits."
                    );
                    return;
                }

                passenger = new Passenger(
                    name.trim(),
                    age,
                    gender.trim(),
                    phone
                );

            } else {
                System.out.println("Invalid passenger choice.");
                return;
            }

            if (passenger == null ||
                !UserValidator.validPhone(passenger.getPhone())) {

                System.out.println(
                    "Invalid phone number. Enter exactly 10 digits."
                );
                return;
            }

            Date date = null;

            while (date == null) {
                String dateInput = InputHelper.readLine(
                    "Journey date (YYYY-MM-DD): "
                );

                date = JourneyDateService.parse(dateInput);
            }

        
            BookingTask task = new BookingTask(
                s,
                SessionManager.getUserId(),
                train,
                passenger,
                date
            );

            
            Thread t = new Thread(task);
            t.start();

            
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Booking interrupted.");
                return;
            }

            
            String pnr = task.getPnr();

            if (pnr != null) {

                System.out.println("\nWould you like to order food?");
                System.out.println("1. Yes");
                System.out.println("2. No");

                int foodChoice = InputHelper.readInt("Choose: ");

                if (foodChoice == 1) {
                    FoodMenu.show(pnr);
                } else if (foodChoice == 2) {
                    System.out.println("You can order food later.");
                } else {
                    System.out.println(
                        "Invalid choice. You can order food later."
                    );
                }

                
                s.displayTicket(SessionManager.getUserId(), pnr);
            } else {
                System.out.println("Ticket booking failed.");
            }

        } else if (c == 2) {

            String pnr = InputHelper.readLine("PNR: ");

            System.out.println(
                s.cancel(SessionManager.getUserId(), pnr)
                ? "Ticket cancelled."
                : "Cancellation failed."
            );

        } else if (c == 3) {

            s.history(SessionManager.getUserId());

        } else {
            System.out.println("Invalid choice.");
        }
    }
}
