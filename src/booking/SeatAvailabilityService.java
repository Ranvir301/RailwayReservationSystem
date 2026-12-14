package booking;

import common.DBConnection;
import java.sql.*;

public class SeatAvailabilityService {

    public int availableSeats(int trainId) {
        try (Connection c = DBConnection.getConnection(); PreparedStatement s = c.prepareStatement("SELECT available_seats FROM trains WHERE train_id=?")) {
            s.setInt(1, trainId);
            try (ResultSet r = s.executeQuery()) {
                if (r.next()) {
                    return r.getInt(1);
            
                }}
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }
}
