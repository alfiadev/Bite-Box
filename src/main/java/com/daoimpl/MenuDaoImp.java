package com.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.bitebox.dao.MenuDao;
import com.bitebox.model.Menu;

public class MenuDaoImp implements MenuDao {

    private static final String INSERT_QUERY = "INSERT INTO menu (`name`,`price`,`description`,`imagePath`,`isAvailable`,`restaurantId`,`ratings`) VALUES(?,?,?,?,?,?,?)";
    private static final String UPDATE_QUERY = "UPDATE `menu` SET `name`=?, `price`=?, `description`=?, `imagePath`=?, `isAvailable`=?, `restaurantId`=?, `ratings`=? WHERE `menuId`=?";
    private static final String SELECT_QUERY = "SELECT * FROM `menu` WHERE `menuId`=?";
    private static final String DELETE_QUERY = "DELETE FROM `menu` WHERE `menuId`=?";
    private static final String SELECT_ALL_QUERY = "SELECT * FROM `menu`";
    private static final String SELECT_MENU_BY_RESTAURANT = "SELECT * FROM menu WHERE restaurantId = ?";
    private static final String SEARCH_QUERY = "SELECT * FROM menu WHERE name LIKE ? OR description LIKE ?";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // Driver missing — print for dev
            e.printStackTrace();
        }
    }

    // Helper: read env vars and return a new Connection (with localhost default for local dev)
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
    public void addMenu(Menu menu) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_QUERY)) {

            pstmt.setString(1, menu.getName());
            pstmt.setDouble(2, menu.getPrice());
            pstmt.setString(3, menu.getDescription());
            pstmt.setString(4, menu.getImagePath());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setInt(6, menu.getRestaurantId());
            pstmt.setDouble(7, menu.getRatings());

            pstmt.executeUpdate();
            System.out.println("✅ Menu item added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateMenu(Menu menu) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(UPDATE_QUERY)) {

            pstmt.setString(1, menu.getName());
            pstmt.setDouble(2, menu.getPrice());
            pstmt.setString(3, menu.getDescription());
            pstmt.setString(4, menu.getImagePath());
            pstmt.setBoolean(5, menu.isAvailable());
            pstmt.setInt(6, menu.getRestaurantId());
            pstmt.setDouble(7, menu.getRatings());
            pstmt.setInt(8, menu.getMenuId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Menu getMenu(int menuId) {
        Menu menu = null;
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_QUERY)) {

            pstmt.setInt(1, menuId);
            try (ResultSet res = pstmt.executeQuery()) {
                if (res.next()) {
                    String name = res.getString("name");
                    double price = res.getDouble("price");
                    String description = res.getString("description");
                    String imagePath = res.getString("imagePath");
                    boolean isAvailable = res.getBoolean("isAvailable");
                    int restaurantId = res.getInt("restaurantId");
                    double ratings = res.getDouble("ratings");

                    menu = new Menu(menuId, name, price, description, imagePath, isAvailable, restaurantId, ratings);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menu;
    }

    @Override
    public void deleteMenu(int menuId) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DELETE_QUERY)) {

            pstmt.setInt(1, menuId);
            pstmt.executeUpdate();
            System.out.println("🗑️ Menu deleted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Menu> getAllMenus() {
        List<Menu> menuList = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_ALL_QUERY);
             ResultSet res = pstmt.executeQuery()) {

            while (res.next()) {
                int menuId = res.getInt("menuId");
                String name = res.getString("name");
                double price = res.getDouble("price");
                String description = res.getString("description");
                String imagePath = res.getString("imagePath");
                boolean isAvailable = res.getBoolean("isAvailable");
                int restaurantId = res.getInt("restaurantId");
                double ratings = res.getDouble("ratings");

                Menu menu = new Menu(menuId, name, price, description, imagePath, isAvailable, restaurantId, ratings);
                menuList.add(menu);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menuList;
    }

    @Override
    public List<Menu> getMenuByRestaurantId(int restaurantId) {
        List<Menu> menuList = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_MENU_BY_RESTAURANT)) {

            pstmt.setInt(1, restaurantId);
            try (ResultSet res = pstmt.executeQuery()) {
                while (res.next()) {
                    int menuId = res.getInt("menuId");
                    String name = res.getString("name");
                    double price = res.getDouble("price");
                    String description = res.getString("description");
                    String imagePath = res.getString("imagePath");
                    boolean isAvailable = res.getBoolean("isAvailable");
                    double ratings = res.getDouble("ratings");

                    Menu menu = new Menu(menuId, name, price, description, imagePath, isAvailable, restaurantId, ratings);
                    menuList.add(menu);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menuList;
    }

    @Override
    public List<Menu> searchMenu(String keyword) {
        List<Menu> list = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SEARCH_QUERY)) {

            String searchValue = "%" + keyword + "%";
            pstmt.setString(1, searchValue);
            pstmt.setString(2, searchValue);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Menu m = new Menu(
                        rs.getInt("menuId"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getString("description"),
                        rs.getString("imagePath"),
                        rs.getBoolean("isAvailable"),
                        rs.getInt("restaurantId"),
                        rs.getDouble("ratings")
                    );
                    list.add(m);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
