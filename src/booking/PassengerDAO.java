
package booking;

import common.DBConnection;
import java.sql.*;

public class PassengerDAO {

    public int add(Passenger p) throws SQLException {

        String q = "INSERT INTO passengers(name,age,gender,phone) VALUES(?,?,?,?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement s = c.prepareStatement(q, Statement.RETURN_GENERATED_KEYS)) {

            s.setString(1, p.getName());
            s.setInt(2, p.getAge());
            s.setString(3, p.getGender());
            s.setString(4, p.getPhone());

            s.executeUpdate();

            try (ResultSet r = s.getGeneratedKeys()) {
                if (r.next()) {
                    return r.getInt(1);
                }
            }
        }

        return 0;
    }

    // Fetch logged-in user's name and phone
    public Passenger getUserDetails(int userId) throws SQLException {

        String q = "SELECT name, phone FROM users WHERE user_id = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement s = c.prepareStatement(q)) {

            s.setInt(1, userId);

            try (ResultSet r = s.executeQuery()) {

                if (r.next()) {
                    String name = r.getString("name");
                    String phone = r.getString("phone");

                    return new Passenger(name, 0, "", phone);
                }
            }
        }

        return null;
    }
}
