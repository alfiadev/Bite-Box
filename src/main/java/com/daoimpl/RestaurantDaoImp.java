package com.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.bitebox.dao.RestaurantDao;
import com.bitebox.model.Restaurant;

public class RestaurantDaoImp implements RestaurantDao {

    private static final String INSERT_QUERY =
            "INSERT INTO `restaurant` (`name`,`imagePath`,`address`,`phone`,`eta`,`isActive`,`rating`,`restaurantOwnerId`,`cuisineType`) VALUES(?,?,?,?,?,?,?,?,?)";

    // Note: updated to include cuisineType in UPDATE so parameters line up
    private static final String UPDATE_QUERY =
            "UPDATE restaurant SET `name`=?, `imagePath`=?, `address`=?, `phone`=?, `eta`=?, `isActive`=?, `rating`=?, `restaurantOwnerId`=?, `cuisineType`=? WHERE `restaurantId`=?";

    private static final String SELECT_QUERY = "SELECT * FROM restaurant WHERE restaurantId=?";
    private static final String DELETE_QUERY = "DELETE FROM restaurant WHERE restaurantId =?";
    private static final String SELECT_ALL_QUERY = "SELECT * FROM `restaurant`";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // Helper: create a new connection using environment variables (with localhost defaults)
    private Connection getConnection() throws SQLException {
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String pass = System.getenv("DB_PASS");

        if (url == null || url.isBlank()) {
            url = "jdbc:mysql://localhost:3306/bitebox?useSSL=false&serverTimezone=UTC";
        }
        if (user == null || user.isBlank()) user = "root";
        if (pass == null || pass.isBlank()) pass = "root";

        return DriverManager.getConnection(url, user, pass);
    }

    @Override
    public void addRestaurant(Restaurant restaurant) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_QUERY)) {

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getImagePath());
            pstmt.setString(3, restaurant.getAddress());
            pstmt.setString(4, restaurant.getPhone());
            pstmt.setTimestamp(5, Timestamp.valueOf(restaurant.getEta()));
            pstmt.setBoolean(6, restaurant.isActive());
            pstmt.setDouble(7, restaurant.getRating());
            pstmt.setInt(8, restaurant.getRestaurantOwnerId());
            pstmt.setString(9, restaurant.getCuisineType());

            pstmt.executeUpdate();
            System.out.println("✅ Restaurant inserted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Restaurant getRestaurant(int restaurantId) {
        Restaurant restaurant = null;
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_QUERY)) {

            pstmt.setInt(1, restaurantId);
            try (ResultSet res = pstmt.executeQuery()) {
                if (res.next()) {
                    String name = res.getString("name");
                    String imagePath = res.getString("imagePath");
                    String address = res.getString("address");
                    String phone = res.getString("phone");
                    Timestamp ts = res.getTimestamp("eta");
                    LocalDateTime eta = ts != null ? ts.toLocalDateTime() : null;
                    boolean isActive = res.getBoolean("isActive");
                    double rating = res.getDouble("rating");
                    int restaurantOwnerId = res.getInt("restaurantOwnerId");
                    String cuisineType = res.getString("cuisineType");

                    restaurant = new Restaurant(name, imagePath, address, phone, eta, isActive, rating, restaurantOwnerId, cuisineType);
                    restaurant.setRestaurantId(restaurantId);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurant;
    }

    @Override
    public void deleteRestaurant(int restaurantId) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DELETE_QUERY)) {

            pstmt.setInt(1, restaurantId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateRestaurant(Restaurant restaurant) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(UPDATE_QUERY)) {

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getImagePath());
            pstmt.setString(3, restaurant.getAddress());
            pstmt.setString(4, restaurant.getPhone());
            pstmt.setTimestamp(5, Timestamp.valueOf(restaurant.getEta()));
            pstmt.setBoolean(6, restaurant.isActive());
            pstmt.setDouble(7, restaurant.getRating());
            pstmt.setInt(8, restaurant.getRestaurantOwnerId());
            pstmt.setString(9, restaurant.getCuisineType());
            pstmt.setInt(10, restaurant.getRestaurantId());

            pstmt.executeUpdate();
            System.out.println("✅ Restaurant updated successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Restaurant> getAllRestaurant() {
        List<Restaurant> restaurantList = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_ALL_QUERY);
             ResultSet res = pstmt.executeQuery()) {

            while (res.next()) {
                int restaurantId = res.getInt("restaurantId");
                String name = res.getString("name");
                String imagePath = res.getString("imagePath");
                String address = res.getString("address");
                String phone = res.getString("phone");
                Timestamp ts = res.getTimestamp("eta");
                LocalDateTime eta = ts != null ? ts.toLocalDateTime() : null;
                boolean isActive = res.getBoolean("isActive");
                double rating = res.getDouble("rating");
                int restaurantOwnerId = res.getInt("restaurantOwnerId");
                String cuisineType = res.getString("cuisineType");

                Restaurant restaurant = new Restaurant(name, imagePath, address, phone, eta, isActive, rating, restaurantOwnerId, cuisineType);
                restaurant.setRestaurantId(restaurantId);
                restaurantList.add(restaurant);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurantList;
    }

    @Override
    public Restaurant getRestaurantById(int restaurantId) {
        // just call getRestaurant for single responsibility
        return getRestaurant(restaurantId);
    }
}
