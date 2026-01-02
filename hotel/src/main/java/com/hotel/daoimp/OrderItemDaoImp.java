package com.hotel.daoimp;

import java.sql.*;
import java.util.*;

import com.hotel.dao.OrderItemDao;
import com.hotel.models.OrderItem;
import com.hotel.utils.DbConnection;

public class OrderItemDaoImp implements OrderItemDao {

    DbConnection db = new DbConnection();
    private Connection connect = db.connectToDb();

    private final String ADD_ORDER_ITEM =
        "INSERT INTO order_items (order_id, menu_id, total_amount) VALUES (?, ?, ?)";

    private final String GET_ORDER_ITEM =
        "SELECT * FROM order_items WHERE order_item_id = ?";

    private final String GET_ALL_ORDER_ITEMS =
        "SELECT * FROM order_items";

    private final String DELETE_ORDER_ITEM =
        "DELETE FROM order_items WHERE order_item_id = ?";

    @Override
    public void addOrderItem(OrderItem item) {

        try (PreparedStatement ps = connect.prepareStatement(ADD_ORDER_ITEM)) {

            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getMenuId());
            ps.setDouble(3, item.getTotalAmount());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public OrderItem getOrderItem(int id) {

        OrderItem item = null;

        try (PreparedStatement ps = connect.prepareStatement(GET_ORDER_ITEM)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                item = new OrderItem();
                item.setOrderItemId(rs.getInt("order_item_id"));
                item.setOrderId(rs.getInt("order_id"));
                item.setMenuId(rs.getInt("menu_id"));
                item.setTotalAmount(rs.getDouble("total_amount"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return item;
    }

    @Override
    public List<OrderItem> getAllOrderItem() {

        List<OrderItem> list = new ArrayList<>();

        try (PreparedStatement ps = connect.prepareStatement(GET_ALL_ORDER_ITEMS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                OrderItem item = new OrderItem();
                item.setOrderItemId(rs.getInt("order_item_id"));
                item.setOrderId(rs.getInt("order_id"));
                item.setMenuId(rs.getInt("menu_id"));
                item.setTotalAmount(rs.getDouble("total_amount"));

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void deleteOrderItem(int id) {

        try (PreparedStatement ps = connect.prepareStatement(DELETE_ORDER_ITEM)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public OrderItem updateOrderItem(int id) {
        return getOrderItem(id);
    }
}
