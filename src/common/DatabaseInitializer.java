package common;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initializeDatabase() {

        try (Connection con = DBConnection.getConnection(); Statement stmt = con.createStatement()) {

            // 1. USERS TABLE
            String usersTable
                    = "CREATE TABLE IF NOT EXISTS users ("
                    + "user_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "name VARCHAR(100) NOT NULL, "
                    + "email VARCHAR(100) NOT NULL UNIQUE, "
                    + "password VARCHAR(255) NOT NULL, "
                    + "phone VARCHAR(15) NOT NULL, "
                    + "role VARCHAR(20) DEFAULT 'USER', "
                    + "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP"
                    + ")";

            stmt.executeUpdate(usersTable);

            // 2. TRAINS TABLE
            String trainsTable
                    = "CREATE TABLE IF NOT EXISTS trains ("
                    + "train_id INT PRIMARY KEY, "
                    + "train_name VARCHAR(100) NOT NULL, "
                    + "source VARCHAR(100) NOT NULL, "
                    + "destination VARCHAR(100) NOT NULL, "
                    + "departure_time TIME NOT NULL, "
                    + "arrival_time TIME NOT NULL, "
                    + "total_seats INT NOT NULL, "
                    + "available_seats INT NOT NULL DEFAULT 0, "
                    + "fare DECIMAL(10,2) NOT NULL"
                    + ")";

            stmt.executeUpdate(trainsTable);

            // 3. PASSENGERS TABLE
            String passengersTable
                    = "CREATE TABLE IF NOT EXISTS passengers ("
                    + "passenger_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "name VARCHAR(100) NOT NULL, "
                    + "age INT NOT NULL, "
                    + "gender VARCHAR(20) NOT NULL ,"
                    + "phone VARCHAR(15) NOT NULL"
                    + ")";

            stmt.executeUpdate(passengersTable);

            // 4. BOOKINGS TABLE
            String bookingsTable
                    = "CREATE TABLE IF NOT EXISTS bookings ("
                    + "pnr VARCHAR(30) PRIMARY KEY, "
                    + "user_id INT NOT NULL, "
                    + "train_id INT NOT NULL, "
                    + "passenger_id INT NOT NULL, "
                    + "seat_number INT NOT NULL, "
                    + "booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
                    + "journey_date DATE NOT NULL, "
                    + "fare DECIMAL(10,2) NOT NULL, "
                    + "status VARCHAR(20) DEFAULT 'CONFIRMED', "
                    + "FOREIGN KEY (user_id) REFERENCES users(user_id), "
                    + "FOREIGN KEY (train_id) REFERENCES trains(train_id), "
                    + "FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id)"
                    + ")";

            stmt.executeUpdate(bookingsTable);

            // 5. FOOD ITEMS TABLE
            String foodItemsTable
                    = "CREATE TABLE IF NOT EXISTS food_items ("
                    + "food_item_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "item_name VARCHAR(100) NOT NULL, "
                    + "price DECIMAL(10,2) NOT NULL, "
                    + "quantity INT NOT NULL DEFAULT 0, "
                    + "available BOOLEAN DEFAULT TRUE"
                    + ")";

            stmt.executeUpdate(foodItemsTable);

            // 6. FOOD ORDERS TABLE
            String foodOrdersTable
                    = "CREATE TABLE IF NOT EXISTS food_orders ("
                    + "food_order_id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "pnr VARCHAR(30) NOT NULL, "
                    + "food_item_id INT NOT NULL, "
                    + "quantity INT NOT NULL, "
                    + "total_price DECIMAL(10,2) NOT NULL, "
                    + "status VARCHAR(20) DEFAULT 'ACTIVE', "
                    + "order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
                    + "FOREIGN KEY (pnr) REFERENCES bookings(pnr), "
                    + "FOREIGN KEY (food_item_id) REFERENCES food_items(food_item_id)"
                    + ")";

            stmt.executeUpdate(foodOrdersTable);

            System.out.println("==================================");
            System.out.println("DATABASE INITIALIZED SUCCESSFULLY");
            System.out.println("All 6 tables are ready!");
            System.out.println("==================================");

        } catch (SQLException e) {

            System.out.println("Database initialization failed!");
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        initializeDatabase();
    }
}
