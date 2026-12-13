
package booking;

import common.DBConnection;
import java.math.BigDecimal;
import java.sql.*;

public class BookingDAO {

    // Create a new ticket
    public boolean create(int user, int train, int passenger,
                          java.sql.Date date, String pnr) {

        String q = "SELECT available_seats, fare, total_seats " +
                   "FROM trains WHERE train_id=? FOR UPDATE";

        try (Connection c = DBConnection.getConnection()) {

            c.setAutoCommit(false);

            try (PreparedStatement s = c.prepareStatement(q)) {

                s.setInt(1, train);

                try (ResultSet r = s.executeQuery()) {

                    if (!r.next() || r.getInt("available_seats") < 1) {
                        c.rollback();
                        System.out.println("No seats available or invalid train.");
                        return false;
                    }

                    int seat = r.getInt("total_seats")
                               - r.getInt("available_seats") + 1;

                    BigDecimal fare = r.getBigDecimal("fare");

                    String insert = "INSERT INTO bookings " +
                        "(pnr,user_id,train_id,passenger_id,journey_date," +
                        "seat_number,fare,status) " +
                        "VALUES(?,?,?,?,?,?,?,'CONFIRMED')";

                    try (PreparedStatement ins = c.prepareStatement(insert)) {

                        ins.setString(1, pnr);
                        ins.setInt(2, user);
                        ins.setInt(3, train);
                        ins.setInt(4, passenger);
                        ins.setDate(5, date);
                        ins.setInt(6, seat);
                        ins.setBigDecimal(7, fare);

                        ins.executeUpdate();
                    }

                    try (PreparedStatement up = c.prepareStatement(
                        "UPDATE trains SET available_seats=available_seats-1 " +
                        "WHERE train_id=?")) {

                        up.setInt(1, train);
                        up.executeUpdate();
                    }

                    c.commit();
                    return true;
                }

            } catch (SQLException e) {
                c.rollback();
                System.out.println("Booking failed: " + e.getMessage());
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Booking failed: " + e.getMessage());
            return false;
        }
    }


    // Cancel ticket and its active food orders
    public boolean cancel(String pnr, int user) {

        try (Connection c = DBConnection.getConnection()) {

            c.setAutoCommit(false);

            try {

                int train;

                String check = "SELECT train_id, status FROM bookings " +
                               "WHERE pnr=? AND user_id=? FOR UPDATE";

                try (PreparedStatement s = c.prepareStatement(check)) {

                    s.setString(1, pnr);
                    s.setInt(2, user);

                    try (ResultSet r = s.executeQuery()) {

                        if (!r.next() ||
                            !"CONFIRMED".equals(r.getString("status"))) {

                            c.rollback();
                            return false;
                        }

                        train = r.getInt("train_id");
                    }
                }

                // Restore stock for active food orders
                String foodQuery = "SELECT food_item_id, quantity " +
                                   "FROM food_orders " +
                                   "WHERE pnr=? AND status='ACTIVE' FOR UPDATE";

                try (PreparedStatement s = c.prepareStatement(foodQuery)) {

                    s.setString(1, pnr);

                    try (ResultSet r = s.executeQuery()) {

                        while (r.next()) {

                            int foodId = r.getInt("food_item_id");
                            int quantity = r.getInt("quantity");

                            String restore = "UPDATE food_items " +
                                "SET quantity=quantity+? WHERE food_item_id=?";

                            try (PreparedStatement up =
                                     c.prepareStatement(restore)) {

                                up.setInt(1, quantity);
                                up.setInt(2, foodId);
                                up.executeUpdate();
                            }
                        }
                    }
                }

                String cancelFood = "UPDATE food_orders " +
                    "SET status='CANCELLED' " +
                    "WHERE pnr=? AND status='ACTIVE'";

                try (PreparedStatement s = c.prepareStatement(cancelFood)) {
                    s.setString(1, pnr);
                    s.executeUpdate();
                }

                String cancelTicket = "UPDATE bookings " +
                    "SET status='CANCELLED' WHERE pnr=?";

                try (PreparedStatement s = c.prepareStatement(cancelTicket)) {
                    s.setString(1, pnr);
                    s.executeUpdate();
                }

                String restoreSeat = "UPDATE trains " +
                    "SET available_seats=available_seats+1 WHERE train_id=?";

                try (PreparedStatement s = c.prepareStatement(restoreSeat)) {
                    s.setInt(1, train);
                    s.executeUpdate();
                }

                c.commit();

                System.out.println("Ticket and associated food orders cancelled.");
                return true;

            } catch (SQLException e) {
                c.rollback();
                System.out.println("Cancellation failed: " + e.getMessage());
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return false;
        }
    }


    // SQL query used for displaying ticket details
    private String ticketQuery() {

        return "SELECT b.pnr, b.user_id, b.train_id, b.passenger_id, " +
            "b.journey_date, b.seat_number, b.fare, b.status, " +
            "p.name, t.train_name, t.source, t.destination, " +
            "COALESCE(f.food_total, 0) AS food_total " +

            "FROM bookings b " +
            "JOIN passengers p ON b.passenger_id=p.passenger_id " +
            "JOIN trains t ON b.train_id=t.train_id " +

            "LEFT JOIN (" +
            "SELECT pnr, SUM(total_price) AS food_total " +
            "FROM food_orders WHERE status='ACTIVE' GROUP BY pnr" +
            ") f ON b.pnr=f.pnr ";
    }


    // Convert database result into a Ticket object
    private Ticket makeTicket(ResultSet r) throws SQLException {

        BigDecimal fare = r.getBigDecimal("fare");
        BigDecimal food = r.getBigDecimal("food_total");

        return new Ticket(
            r.getString("pnr"),
            r.getString("status"),
            r.getString("name"),
            r.getString("train_name"),
            r.getString("source"),
            r.getString("destination"),
            r.getInt("user_id"),
            r.getInt("train_id"),
            r.getInt("passenger_id"),
            r.getDate("journey_date"),
            r.getInt("seat_number"),
            fare,
            food
        );
    }


    // Display one ticket after booking
    public void displayTicket(int user, String pnr) {

        String q = ticketQuery() + "WHERE b.user_id=? AND b.pnr=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement s = c.prepareStatement(q)) {

            s.setInt(1, user);
            s.setString(2, pnr);

            try (ResultSet r = s.executeQuery()) {

                if (r.next()) {
                    Ticket ticket = makeTicket(r);
                    ticket.display();
                } else {
                    System.out.println("Ticket details not found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to display ticket: " + e.getMessage());
        }
    }


    // Display booking history using the same ticket format
    public void history(int user) {

        String q = ticketQuery() +
                   "WHERE b.user_id=? ORDER BY b.booking_date DESC";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement s = c.prepareStatement(q)) {

            s.setInt(1, user);

            try (ResultSet r = s.executeQuery()) {

                boolean found = false;

                while (r.next()) {

                    found = true;

                    Ticket ticket = makeTicket(r);
                    ticket.display();
                }

                if (!found) {
                    System.out.println("No booking history found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Unable to display booking history: "
                               + e.getMessage());
        }
    }
}
