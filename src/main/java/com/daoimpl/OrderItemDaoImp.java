package com.daoimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.bitebox.dao.OrderItemDao;
import com.bitebox.model.OrderItem;

public class OrderItemDaoImp implements OrderItemDao {

    private static final String INSERT_QUERY = "INSERT INTO `orderitems`(`menuId`,`userId`,`orderId`,`quantity`,`name`,`rating`,`itemPrice`) VALUES(?,?,?,?,?,?,?)";
    private static final String UPDATE_QUERY = "UPDATE `orderitems` SET `menuId`=? ,`userId`=?,`orderId`=?,`quantity`=?,`name`=?,`rating`=?,`itemPrice`=? WHERE `orderItemId`=?";
    private static final String SELECT_QUERY = "SELECT * FROM `orderitems` WHERE `orderItemId`=?";
    private static final String DELETE_QUERY = "DELETE FROM orderitems WHERE orderItemId=?";
    private static final String SELECT_ALL_QUERY = "SELECT * FROM orderitems";
    private static final String GET_ITEMS_BY_USER =
            "SELECT oi.*, m.imagePath FROM orderitems oi LEFT JOIN menu m ON oi.menuId = m.menuId WHERE oi.userId = ? ORDER BY oi.orderId DESC";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // helper to obtain connection from env (fallback to localhost for dev)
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
    public void addOrderItem(OrderItem item) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_QUERY)) {

            pstmt.setInt(1, item.getMenuId());
            pstmt.setInt(2, item.getUserId());
            pstmt.setInt(3, item.getOrderId());
            pstmt.setInt(4, item.getQuantity());
            pstmt.setString(5, item.getName());
            pstmt.setDouble(6, item.getRating());
            pstmt.setDouble(7, item.getItemPrice());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateOrderItem(OrderItem item) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(UPDATE_QUERY)) {

            pstmt.setInt(1, item.getMenuId());
            pstmt.setInt(2, item.getUserId());
            pstmt.setInt(3, item.getOrderId());
            pstmt.setInt(4, item.getQuantity());
            pstmt.setString(5, item.getName());
            pstmt.setDouble(6, item.getRating());
            pstmt.setDouble(7, item.getItemPrice());
            pstmt.setInt(8, item.getOrderItemId());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public OrderItem getOrderItem(int itemId) {
        OrderItem item = null;
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_QUERY)) {

            pstmt.setInt(1, itemId);
            try (ResultSet res = pstmt.executeQuery()) {
                if (res.next()) {
                    int orderItemId = res.getInt("orderItemId");
                    int menuId = res.getInt("menuId");
                    int userId = res.getInt("userId");
                    int orderId = res.getInt("orderId");
                    int quantity = res.getInt("quantity");
                    String name = res.getString("name");
                    double rating = res.getDouble("rating");
                    double itemPrice = res.getDouble("itemPrice");
                    String imagePath = res.getString("imagePath");

                    item = new OrderItem(orderItemId, menuId, userId, orderId, quantity, name, rating, itemPrice);
                    item.setImagePath(imagePath);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return item;
    }

    @Override
    public void deleteOrderItem(int itemId) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DELETE_QUERY)) {

            pstmt.setInt(1, itemId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<OrderItem> getAllOrderItem() {
        List<OrderItem> itemList = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_ALL_QUERY);
             ResultSet res = pstmt.executeQuery()) {

            while (res.next()) {
                int orderItemId = res.getInt("orderItemId");
                int menuId = res.getInt("menuId");
                int userId = res.getInt("userId");
                int orderId = res.getInt("orderId");
                int quantity = res.getInt("quantity");
                String name = res.getString("name");
                double rating = res.getDouble("rating");
                double itemPrice = res.getDouble("itemPrice");
                String imagePath = res.getString("imagePath");

                OrderItem item = new OrderItem(orderItemId, menuId, userId, orderId, quantity, name, rating, itemPrice);
                item.setImagePath(imagePath);
                itemList.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return itemList;
    }

    @Override
    public List<OrderItem> getOrderItemsByUserId(int userId) {
        List<OrderItem> itemList = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(GET_ITEMS_BY_USER)) {

            pstmt.setInt(1, userId);
            try (ResultSet res = pstmt.executeQuery()) {
                while (res.next()) {
                    int orderItemId = res.getInt("orderItemId");
                    int menuId = res.getInt("menuId");
                    int orderId = res.getInt("orderId");
                    int quantity = res.getInt("quantity");
                    String name = res.getString("name");
                    double rating = res.getDouble("rating");
                    double itemPrice = res.getDouble("itemPrice");
                    String imagePath = res.getString("imagePath");

                    OrderItem item = new OrderItem(orderItemId, menuId, userId, orderId, quantity, name, rating, itemPrice);
                    item.setImagePath(imagePath);
                    itemList.add(item);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return itemList;
    }
}
