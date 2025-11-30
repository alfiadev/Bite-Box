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

import com.bitebox.dao.UserDao;
import com.bitebox.model.User;

public class UserDaoImp implements UserDao {

    private static final String INSERT_QUERY = "INSERT INTO users (name, email, phoneNo, address, userName, password, role, created_at, last_login) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_QUERY = "UPDATE users SET name=?, email=?, phoneNo=?, address=?, userName=?, password=?, role=?, last_login=? WHERE userId=?";
    private static final String SELECT_QUERY = "SELECT * FROM users WHERE userId=?";
    private static final String SELECT_ALL_USERS = "SELECT * FROM users";
    private static final String DELETE_QUERY = "DELETE FROM users WHERE userId=?";
    private static final String SELECT_BY_EMAIL_PASSWORD = "SELECT * FROM users WHERE email=? AND password=?";
    private static final String INSERT_QUERY2 = "INSERT INTO users (name, email, userName, password) VALUES (?, ?, ?, ?)";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // If driver missing, fail fast during development
            e.printStackTrace();
        }
    }

    // Helper: read env vars and return a connection
    private Connection getConnection() throws SQLException {
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String pass = System.getenv("DB_PASS");

        // Local defaults for development only (optional)
        if (url == null || url.isBlank()) {
            url = "jdbc:mysql://localhost:3306/bitebox?useSSL=false&serverTimezone=UTC";
        }
        if (user == null) user = "root";
        if (pass == null) pass = "root";

        return DriverManager.getConnection(url, user, pass);
    }

    @Override
    public void addUser(User user) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_QUERY)) {

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPhoneNo());
            pstmt.setString(4, user.getAddress());
            pstmt.setString(5, user.getUserName());
            pstmt.setString(6, user.getPassword());
            pstmt.setString(7, user.getRole());
            pstmt.setObject(8, user.getCreated_at());
            pstmt.setObject(9, user.getLast_login());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateUser(User user) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(UPDATE_QUERY)) {

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPhoneNo());
            pstmt.setString(4, user.getAddress());
            pstmt.setString(5, user.getUserName());
            pstmt.setString(6, user.getPassword());
            pstmt.setString(7, user.getRole());
            pstmt.setTimestamp(8, Timestamp.valueOf(user.getLast_login()));
            pstmt.setInt(9, user.getUserId());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public User getUser(int userId) {
        User user = null;
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_QUERY)) {

            pstmt.setInt(1, userId);
            try (ResultSet res = pstmt.executeQuery()) {
                if (res.next()) {
                    String name = res.getString("name");
                    String email = res.getString("email");
                    String phoneNo = res.getString("phoneNo");
                    String address = res.getString("address");
                    String userName = res.getString("userName");
                    String password = res.getString("password");
                    String role = res.getString("role");
                    LocalDateTime created_at = null;
                    LocalDateTime last_login = null;
                    Timestamp ts1 = res.getTimestamp("created_at");
                    Timestamp ts2 = res.getTimestamp("last_login");
                    if (ts1 != null) created_at = ts1.toLocalDateTime();
                    if (ts2 != null) last_login = ts2.toLocalDateTime();

                    user = new User(userId, name, email, phoneNo, address, userName, password, role, created_at, last_login);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public void deleteUser(int userId) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DELETE_QUERY)) {

            pstmt.setInt(1, userId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<User> getAllUsers() {
        List<User> userList = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_ALL_USERS);
             ResultSet res = pstmt.executeQuery()) {

            while (res.next()) {
                int userId = res.getInt("userId");
                String name = res.getString("name");
                String email = res.getString("email");
                String phoneNo = res.getString("phoneNo");
                String address = res.getString("address");
                String userName = res.getString("userName");
                String password = res.getString("password");
                String role = res.getString("role");
                LocalDateTime created_at = null;
                LocalDateTime last_login = null;
                Timestamp ts1 = res.getTimestamp("created_at");
                Timestamp ts2 = res.getTimestamp("last_login");
                if (ts1 != null) created_at = ts1.toLocalDateTime();
                if (ts2 != null) last_login = ts2.toLocalDateTime();

                User user = new User(userId, name, email, phoneNo, address, userName, password, role, created_at, last_login);
                userList.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userList;
    }

    @Override
    public User validateUser(String email, String password) {
        User user = null;
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_BY_EMAIL_PASSWORD)) {

            pstmt.setString(1, email);
            pstmt.setString(2, password);
            try (ResultSet res = pstmt.executeQuery()) {
                if (res.next()) {
                    user = new User();
                    user.setUserId(res.getInt("userId"));
                    user.setName(res.getString("name"));
                    user.setEmail(res.getString("email"));
                    user.setPhoneNo(res.getString("phoneNo"));
                    user.setAddress(res.getString("address"));
                    user.setUserName(res.getString("userName"));
                    user.setPassword(res.getString("password"));
                    user.setRole(res.getString("role"));
                    Timestamp created_at = res.getTimestamp("created_at");
                    Timestamp last_login = res.getTimestamp("last_login");
                    if (created_at != null) user.setCreated_at(created_at.toLocalDateTime());
                    if (last_login != null) user.setLast_login(last_login.toLocalDateTime());
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public boolean registerUser(String name, String email, String userName, String password) {
        boolean isInserted = false;
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_QUERY2)) {

            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, userName);
            pstmt.setString(4, password);

            int rows = pstmt.executeUpdate();
            if (rows > 0) isInserted = true;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return isInserted;
    }
}
