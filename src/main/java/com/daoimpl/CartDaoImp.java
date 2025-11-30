package com.daoimpl;

import java.sql.*;
import java.util.*;
import com.bitebox.dao.CartDao;
import com.bitebox.model.Cart;

public class CartDaoImp implements CartDao {

    private static final String INSERT_QUERY =
        "INSERT INTO cart (userId, menuId, quantity, name, price, imagePath) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_QUERY =
        "UPDATE cart SET quantity = ? WHERE cartId = ?";
    private static final String DELETE_QUERY =
        "DELETE FROM cart WHERE cartId = ?";
    private static final String SELECT_BY_USER =
        "SELECT c.*, m.restaurantId, m.name AS menuName, m.imagePath FROM cart c JOIN menu m ON c.menuId = m.menuId WHERE c.userId = ?";
    private static final String CLEAR_CART =
        "DELETE FROM cart WHERE userId = ?";
    private static final String GET_CART_ITEM =
        "SELECT * FROM cart WHERE userId = ? AND menuId = ?";
    private static final String UPDATE_CART = "UPDATE cart SET quantity = ? WHERE cartId = ?";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // Driver missing — print for dev
            e.printStackTrace();
        }
    }

    // Helper: create a new connection using env vars (with localhost defaults)
    private Connection getConnection() throws SQLException {
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String pass = System.getenv("DB_PASS");

        if (url == null || url.isBlank()) {
            url = "jdbc:mysql://localhost:3306/bitebox?useSSL=false&serverTimezone=UTC";
        }
        if (user == null) user = "root";
        if (pass == null) pass = "root";

        return DriverManager.getConnection(url, user, pass);
    }

    @Override
    public void addToCart(Cart cart) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_QUERY)) {

            ps.setInt(1, cart.getUserId());
            ps.setInt(2, cart.getMenuId());
            ps.setInt(3, cart.getQuantity());
            ps.setString(4, cart.getName());
            ps.setDouble(5, cart.getPrice());
            ps.setString(6, cart.getImagePath());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateCart(Cart cart) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_QUERY)) {

            ps.setInt(1, cart.getQuantity());
            ps.setInt(2, cart.getCartId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteFromCart(int cartId) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_QUERY)) {

            ps.setInt(1, cartId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Cart> getCartByUser(int userId) {
        List<Cart> list = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_USER)) {

            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Cart c = new Cart(
                        rs.getInt("cartId"),
                        rs.getInt("userId"),
                        rs.getInt("menuId"),
                        rs.getInt("quantity"),
                        rs.getString("menuName"),
                        rs.getDouble("price"),
                        rs.getString("imagePath")
                    );
                    list.add(c);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void clearCart(int userId) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(CLEAR_CART)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Cart getCartItem(int userId, int menuId) {
        Cart cart = null;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(GET_CART_ITEM)) {

            ps.setInt(1, userId);
            ps.setInt(2, menuId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    cart = new Cart();
                    cart.setCartId(rs.getInt("cartId"));
                    cart.setUserId(rs.getInt("userId"));
                    cart.setMenuId(rs.getInt("menuId"));
                    cart.setQuantity(rs.getInt("quantity"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cart;
    }

    // update quantity by cartId
    public void updateQuantity(int cartId, int newQuantity) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_CART)) {

            ps.setInt(1, newQuantity);
            ps.setInt(2, cartId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
