
package booking;

import java.sql.*;

public class BookingService {

    private final BookingDAO dao = new BookingDAO();
    private final PassengerDAO passengers = new PassengerDAO();

    // Returns PNR if booking succeeds, otherwise null
    public String book(int userId, int trainId, Passenger p, Date date) {

        try {
            int passengerId = passengers.add(p);

            String pnr = PNRGenerator.generate();

            boolean ok = dao.create(
                userId, trainId, passengerId, date, pnr
            );

            if (ok) {
                return pnr;
            }

            return null;

        } catch (SQLException e) {
            System.out.println("Booking failed: " + e.getMessage());
            return null;
        }
    }

    public void displayTicket(int userId, String pnr) {
        dao.displayTicket(userId, pnr);
    }

    public boolean cancel(int userId, String pnr) {
        return dao.cancel(pnr, userId);
    }

    public void history(int userId) {
        dao.history(userId);
    }
}
