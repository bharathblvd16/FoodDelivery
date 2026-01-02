package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemDAO;
import com.tap.model.OrderItem;
import com.tap.utility.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

    private static final String INSERT_ORDER_ITEM =
        "INSERT INTO order_item (order_id, menu_id, quantity, total_amount) VALUES (?,?,?,?)";

    private static final String GET_ITEMS_BY_ORDER =
        "SELECT * FROM order_item WHERE order_id = ?";

    private static final String DELETE_ITEMS_BY_ORDER =
        "DELETE FROM order_item WHERE order_id = ?";

    // ================= ADD ORDER ITEM =================
    @Override
    public int addOrderItem(OrderItem orderItem) {

        int res = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_ORDER_ITEM)) {

            ps.setInt(1, orderItem.getOrderId());
            ps.setInt(2, orderItem.getMenuId());
            ps.setInt(3, orderItem.getQuantity());
            ps.setDouble(4, orderItem.getTotalAmount());

            res = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return res;
    }

    // ================= GET ITEMS BY ORDER =================
    @Override
    public List<OrderItem> getOrderItemsByOrder(int orderId) {

        List<OrderItem> items = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ITEMS_BY_ORDER)) {

            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                OrderItem item = new OrderItem(
                        rs.getInt("order_item_id"),
                        rs.getInt("order_id"),
                        rs.getInt("menu_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("total_amount")
                );
                items.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    // ================= DELETE ITEMS BY ORDER =================
    @Override
    public int deleteOrderItemsByOrder(int orderId) {

        int res = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_ITEMS_BY_ORDER)) {

            ps.setInt(1, orderId);
            res = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return res;
    }
}
