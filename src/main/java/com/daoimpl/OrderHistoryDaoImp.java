package com.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.bitebox.dao.OrderHistoryDao;
import com.bitebox.model.OrderHistory;

public class OrderHistoryDaoImp implements OrderHistoryDao {

    private static final String INSERT_QUERY = "INSERT INTO orderhistory (orderId, userId) VALUES (?, ?)";
    private static final String SELECT_ALL_QUERY = "SELECT * FROM orderhistory";
    private static final String SELECT_QUERY = "SELECT * FROM orderhistory WHERE userId = ?";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // Driver not found — helpful during development
            e.printStackTrace();
        }
    }

    // Helper: create a new connection using env vars (falls back to localhost)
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
    public boolean addOrderHistory(OrderHistory history) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_QUERY)) {

            pstmt.setInt(1, history.getOrderId());
            pstmt.setInt(2, history.getUserId());
            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<OrderHistory> getAllOrderHistory() {
        List<OrderHistory> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_ALL_QUERY);
             ResultSet res = pstmt.executeQuery()) {

            while (res.next()) {
                OrderHistory h = new OrderHistory();
                h.setHistoryId(res.getInt("historyId"));
                h.setOrderId(res.getInt("orderId"));
                h.setUserId(res.getInt("userId"));
                list.add(h);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<OrderHistory> getOrderHistoryByUserId(int userId) {
        List<OrderHistory> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_QUERY)) {

            pstmt.setInt(1, userId);
            try (ResultSet res = pstmt.executeQuery()) {
                while (res.next()) {
                    OrderHistory h = new OrderHistory();
                    h.setHistoryId(res.getInt("historyId"));
                    h.setOrderId(res.getInt("orderId"));
                    h.setUserId(res.getInt("userId"));
                    list.add(h);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
