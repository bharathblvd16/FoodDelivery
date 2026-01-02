package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDAO;
import com.tap.model.User;
import com.tap.utility.DBConnection;

public class UserDAOImpl implements UserDAO {

    // ================= SQL QUERIES =================

    private static final String INSERT_USER =
        "INSERT INTO user (name, email, password, phone, address, role) VALUES (?, ?, ?, ?, ?, 'Customer')";

    private static final String GET_USER_BY_EMAIL =
        "SELECT * FROM user WHERE email = ?";

    private static final String GET_USER_BY_ID =
        "SELECT * FROM user WHERE user_id = ?";

    private static final String UPDATE_USER =
        "UPDATE user SET name = ?, phone = ?, address = ? WHERE user_id = ?";

    private static final String UPDATE_PASSWORD =
        "UPDATE user SET password = ? WHERE user_id = ?";

    private static final String DELETE_USER =
        "DELETE FROM user WHERE user_id = ?";

    private static final String GET_ALL_USERS =
        "SELECT * FROM user";

    private static final String UPDATE_LAST_LOGIN =
        "UPDATE user SET last_login = CURRENT_TIMESTAMP WHERE user_id = ?";

    // ================= ADD USER =================

    @Override
    public int addUser(User user) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_USER)) {

            ps.setString(1, user.getUsername());     // name
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getPhoneNumber());
            ps.setString(5, user.getAddress());

            result = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // ================= GET USER BY EMAIL =================

    @Override
    public User getUserByEmail(String email) {

        User user = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_USER_BY_EMAIL)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = mapUser(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }

    // ================= GET USER BY ID =================

    @Override
    public User getUser(int userId) {

        User user = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_USER_BY_ID)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = mapUser(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }

    // ================= UPDATE USER =================

    @Override
    public int updateUser(User user) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_USER)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPhoneNumber());
            ps.setString(3, user.getAddress());
            ps.setInt(4, user.getUserId());

            result = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // ================= UPDATE PASSWORD =================

    @Override
    public int updatePassword(int userId, String newPassword) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_PASSWORD)) {

            ps.setString(1, newPassword);
            ps.setInt(2, userId);

            result = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }

    // ================= DELETE USER =================

    @Override
    public void deleteUser(int userId) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_USER)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= GET ALL USERS =================

    @Override
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ALL_USERS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                users.add(mapUser(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }

    // ================= UPDATE LAST LOGIN =================

    @Override
    public void updateLastLogin(int userId) {

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_LAST_LOGIN)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= RESULTSET → USER MAPPER =================

    private User mapUser(ResultSet rs) throws SQLException {

        return new User(
            rs.getInt("user_id"),
            rs.getString("name"),
            rs.getString("password"),
            rs.getString("email"),
            rs.getString("phone"),
            rs.getString("address"),
            rs.getString("role"),
            rs.getTimestamp("created_date"),
            rs.getTimestamp("last_login")
        );
    }
}
