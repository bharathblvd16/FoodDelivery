package com.tap.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.model.Menu;
import com.tap.utility.DBConnection;

public class MenuDAOImpl implements MenuDAO {

    private static final String INSERT =
        "INSERT INTO menu (restaurant_id, item_name, description, price, rating, image_url, cuisine_type, is_available) " +
        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SELECT_BY_ID =
        "SELECT * FROM menu WHERE menu_id = ?";

    private static final String SELECT_BY_RESTAURANT =
        "SELECT * FROM menu WHERE restaurant_id = ?";

    private static final String SELECT_AVAILABLE =
        "SELECT * FROM menu WHERE restaurant_id = ? AND is_available = 1";

    private static final String SELECT_ALL =
        "SELECT * FROM menu";

    private static final String UPDATE =
        "UPDATE menu SET item_name=?, description=?, price=?, rating=?, image_url=?, cuisine_type=?, is_available=? " +
        "WHERE menu_id=?";

    private static final String DELETE =
        "DELETE FROM menu WHERE menu_id=?";

    @Override
    public int addMenu(Menu menu) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT)) {

            ps.setInt(1, menu.getRestaurantId());
            ps.setString(2, menu.getItemName());
            ps.setString(3, menu.getDescription());
            ps.setDouble(4, menu.getPrice());
            ps.setDouble(5, menu.getRating());
            ps.setString(6, menu.getImageURL());
            ps.setString(7, menu.getCuisineType());
            ps.setBoolean(8, menu.isAvailable());

            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public Menu getMenu(int menuId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID)) {

            ps.setInt(1, menuId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapMenu(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Menu> getMenuByRestaurant(int restaurantId) {
        return fetchMenus(SELECT_BY_RESTAURANT, restaurantId);
    }

    @Override
    public List<Menu> getAvailableMenus(int restaurantId) {
        return fetchMenus(SELECT_AVAILABLE, restaurantId);
    }

    @Override
    public List<Menu> getAllMenus() {
        List<Menu> menus = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                menus.add(mapMenu(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menus;
    }

    @Override
    public int updateMenu(Menu menu) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE)) {

            ps.setString(1, menu.getItemName());
            ps.setString(2, menu.getDescription());
            ps.setDouble(3, menu.getPrice());
            ps.setDouble(4, menu.getRating());
            ps.setString(5, menu.getImageURL());
            ps.setString(6, menu.getCuisineType());
            ps.setBoolean(7, menu.isAvailable());
            ps.setInt(8, menu.getMenuId());

            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int deleteMenu(int menuId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE)) {

            ps.setInt(1, menuId);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /* ================= HELPER METHODS ================= */

    private List<Menu> fetchMenus(String sql, int restaurantId) {
        List<Menu> menus = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, restaurantId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                menus.add(mapMenu(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menus;
    }

    private Menu mapMenu(ResultSet rs) throws SQLException {
        return new Menu(
            rs.getInt("menu_id"),
            rs.getInt("restaurant_id"),
            rs.getString("item_name"),
            rs.getString("description"),
            rs.getDouble("price"),
            rs.getDouble("rating"),
            rs.getString("image_url"),
            rs.getString("cuisine_type"),
            rs.getBoolean("is_available")
        );
    }
}
