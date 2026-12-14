package booking;

import common.DBConnection;
import java.sql.*;

public class JourneyStatusService {

    public void markMissedJourneys() {
        String q = "UPDATE bookings b JOIN trains t ON b.train_id=t.train_id SET b.status='MISSED' WHERE b.status='CONFIRMED' AND TIMESTAMP(b.journey_date,t.departure_time)<NOW()";
        try (Connection c = DBConnection.getConnection();
            Statement s = c.createStatement()) {
            s.executeUpdate(q);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
