
package user;

import common.DBConnection;
import java.sql.*;

public class UserDAO {

    // Register user in database
    public boolean register(String name, String email,
                            String password, String phone) {

        String q = "INSERT INTO users(name,email,password,phone,role) " +
                   "VALUES(?,?,?,?, 'USER')";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(q)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, phone);

            int rows = ps.executeUpdate();

            if (rows == 1) {
                
                return true;
            }

            return false;

        } catch (SQLIntegrityConstraintViolationException e) {

            System.out.println("This email is already registered.");
            return false;

        } catch (SQLException e) {

            System.out.println("Registration failed due to a database error.");
            System.out.println("Please try again.");
            return false;
        }
    }

    // Login user
    public User login(String email, String password) {

        String q = "SELECT user_id,name,email,phone,role " +
                   "FROM users WHERE email=? AND password=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(q)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new User(
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("role")
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println("Login failed due to a database error.");
            return null;
        }

        return null;
    }
}

