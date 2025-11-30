package com.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.bitebox.dao.OrderDao;
import com.bitebox.model.Orders;

public class OrderDaoImp implements OrderDao {

    private static final String INSERT_QUERY = "INSERT INTO `orders` (`restaurantId`,`userId`,`totalAmount`,`modeOfPayment`,`status`) VALUES (?,?,?,?,?)";
    private static final String UPDATE_QUERY = "UPDATE `orders` SET `restaurantId`=?,`userId`=?,`totalAmount`=?,`modeOfPayment`=?,`status`=? WHERE `orderId`=?";
    private static final String SELECT_QUERY = "SELECT * FROM orders WHERE orderId=?";
    private static final String DELETE_QUERY = "DELETE FROM orders WHERE orderId=?";
    private static final String SELECT_ALL_QUERY = "SELECT * FROM orders";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // Driver missing — helpful during development
            e.printStackTrace();
        }
    }

    // Helper to get a new connection, reading env vars (falls back to localhost defaults)
    private Connection getConnection() throws SQLException {
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String pass = System.getenv("DB_PASS");

        if (url == null || url.isBlank()) {
            url = "jdbc:mysql://localhost:3306/bitebox?useSSL=false&serverTimezone=UTC";
        }
        if (user == null || user.isBlank()) user = "root";
        if (pass == null) pass = "root";

        return DriverManager.getConnection(url, user, pass);
    }

    @Override
    public void addOrder(Orders orders) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_QUERY)) {

            pstmt.setInt(1, orders.getRestaurantId());
            pstmt.setInt(2, orders.getUserId());
            pstmt.setDouble(3, orders.getTotalAmount());
            pstmt.setString(4, orders.getModeOfPayment());
            pstmt.setString(5, orders.getStatus());

            pstmt.executeUpdate();
            System.out.println("✅ Order added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateOrder(Orders orders) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(UPDATE_QUERY)) {

            pstmt.setInt(1, orders.getRestaurantId());
            pstmt.setInt(2, orders.getUserId());
            pstmt.setDouble(3, orders.getTotalAmount());
            pstmt.setString(4, orders.getModeOfPayment());
            pstmt.setString(5, orders.getStatus());
            pstmt.setInt(6, orders.getOrderId());

            pstmt.executeUpdate();
            System.out.println("✅ Order updated successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Orders getOrder(int orderId) {
        Orders orders = null;
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_QUERY)) {

            pstmt.setInt(1, orderId);
            try (ResultSet res = pstmt.executeQuery()) {
                if (res.next()) {
                    int restaurantId = res.getInt("restaurantId");
                    int userId = res.getInt("userId");
                    double totalAmount = res.getDouble("totalAmount");
                    String modeOfPayment = res.getString("modeOfPayment");
                    String status = res.getString("status");
                    Timestamp orderDate = res.getTimestamp("orderDate");

                    orders = new Orders(orderId, restaurantId, userId, totalAmount, modeOfPayment, status, orderDate);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    @Override
    public void deleteOrder(int orderId) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DELETE_QUERY)) {

            pstmt.setInt(1, orderId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Orders> getAllOrders() {
        List<Orders> orderList = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_ALL_QUERY);
             ResultSet res = pstmt.executeQuery()) {

            while (res.next()) {
                int orderId = res.getInt("orderId");
                int restaurantId = res.getInt("restaurantId");
                int userId = res.getInt("userId");
                double totalAmount = res.getDouble("totalAmount");
                String modeOfPayment = res.getString("modeOfPayment");
                String status = res.getString("status");
                Timestamp orderDate = res.getTimestamp("orderDate");

                Orders orders = new Orders(orderId, restaurantId, userId, totalAmount, modeOfPayment, status, orderDate);
                orderList.add(orders);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orderList;
    }

    public int getLatestOrderIdByUser(int userId) {
        String query = "SELECT orderId FROM orders WHERE userId=? ORDER BY orderId DESC LIMIT 1";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("orderId");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
}
