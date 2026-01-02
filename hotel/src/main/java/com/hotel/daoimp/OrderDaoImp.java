package com.hotel.daoimp;

import java.sql.*;
import java.util.*;

import com.hotel.dao.OrderDao;
import com.hotel.models.Order;
import com.hotel.utils.DbConnection;

public class OrderDaoImp implements OrderDao {

    DbConnection db = new DbConnection();
    private Connection connect = db.connectToDb();

    private final String ADD_ORDER =
        "INSERT INTO orders (user_id, restaurant_id, order_date, total_amount, status, payment_mode) " +
        "VALUES (?, ?, ?, ?, ?, ?)";

    private final String GET_ORDER =
        "SELECT * FROM orders WHERE order_id = ?";

    private final String GET_ALL_ORDERS =
        "SELECT * FROM orders";

    private final String DELETE_ORDER =
        "DELETE FROM orders WHERE order_id = ?";

    @Override
    public int addOrder(Order order) {

        int generatedId = -1;

        try (PreparedStatement ps =
                     connect.prepareStatement(ADD_ORDER, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, order.getUserId());
            ps.setInt(2, order.getRestaurantId());
            ps.setTimestamp(3, order.getOrderDate());
            ps.setDouble(4, order.getTotalAmount());
            ps.setString(5, order.getStatus());
            ps.setString(6, order.getPaymentMode());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                generatedId = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return generatedId;
    }

    @Override
    public Order getOrder(int id) {

        Order order = null;

        try (PreparedStatement ps = connect.prepareStatement(GET_ORDER)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                order = new Order();
                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setRestaurantId(rs.getInt("restaurant_id"));
                order.setOrderDate(rs.getTimestamp("order_date"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setPaymentMode(rs.getString("payment_mode"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return order;
    }

    @Override
    public List<Order> getAllOrders() {

        List<Order> list = new ArrayList<>();

        try (PreparedStatement ps = connect.prepareStatement(GET_ALL_ORDERS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Order order = new Order();
                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setRestaurantId(rs.getInt("restaurant_id"));
                order.setOrderDate(rs.getTimestamp("order_date"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setPaymentMode(rs.getString("payment_mode"));

                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void deleteOrder(int id) {

        try (PreparedStatement ps = connect.prepareStatement(DELETE_ORDER)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Order updateOrder(int id) {
        return getOrder(id);
    }
}
