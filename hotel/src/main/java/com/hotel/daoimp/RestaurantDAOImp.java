package com.hotel.daoimp;

import java.sql.*;
import java.util.*;

import com.hotel.dao.RestaurantDao;
import com.hotel.models.Restaurant;
import com.hotel.utils.DbConnection;

public class RestaurantDAOImp implements RestaurantDao {

    DbConnection db = new DbConnection();
    private Connection connect = db.connectToDb();

    private final String ADD_RESTAURANT =
            "INSERT INTO restaurants (name, cuisine_type, delivery_time, address, admin_user_id, rating, is_active, image_path) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    private final String GET_RESTAURANT =
            "SELECT * FROM restaurants WHERE restaurant_id = ?";

    private final String GET_ALL_RESTAURANTS =
            "SELECT * FROM restaurants";

    private final String DELETE_RESTAURANT =
            "DELETE FROM restaurants WHERE restaurant_id = ?";

    private final String UPDATE_RESTAURANT =
            "UPDATE restaurants SET cuisine_type=?, delivery_time=?, address=?, rating=?, is_active=?, image_path=? " +
            "WHERE restaurant_id=?";

    @Override
    public void addRestaurant(Restaurant r) {

        try (PreparedStatement ps = connect.prepareStatement(ADD_RESTAURANT)) {

            ps.setString(1, r.getName());
            ps.setString(2, r.getCuisineType());
            ps.setString(3, r.getDeliveryTime());
            ps.setString(4, r.getAddress());
            ps.setInt(5, r.getAdminUserId());
            ps.setString(6, r.getRating());
            ps.setBoolean(7, r.isActive());
            ps.setString(8, r.getImagePath());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Restaurant getRestaurant(int id) {

        Restaurant r = null;

        try (PreparedStatement ps = connect.prepareStatement(GET_RESTAURANT)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                r = new Restaurant(
                        rs.getInt("restaurant_id"),
                        rs.getString("name"),
                        rs.getString("cuisine_type"),
                        rs.getString("delivery_time"),
                        rs.getString("address"),
                        rs.getInt("admin_user_id"),
                        rs.getString("rating"),
                        rs.getBoolean("is_active"),
                        rs.getString("image_path")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return r;
    }

    @Override
    public List<Restaurant> getAllRestaurant() {

        List<Restaurant> list = new ArrayList<>();

        try (PreparedStatement ps = connect.prepareStatement(GET_ALL_RESTAURANTS);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Restaurant(
                        rs.getInt("restaurant_id"),
                        rs.getString("name"),
                        rs.getString("cuisine_type"),
                        rs.getString("delivery_time"),
                        rs.getString("address"),
                        rs.getInt("admin_user_id"),
                        rs.getString("rating"),
                        rs.getBoolean("is_active"),
                        rs.getString("image_path")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void deleteRestaurant(int id) {

        try (PreparedStatement ps = connect.prepareStatement(DELETE_RESTAURANT)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateRestaurant(Restaurant r) {

        try (PreparedStatement ps = connect.prepareStatement(UPDATE_RESTAURANT)) {

            ps.setString(1, r.getCuisineType());
            ps.setString(2, r.getDeliveryTime());
            ps.setString(3, r.getAddress());
            ps.setString(4, r.getRating());
            ps.setBoolean(5, r.isActive());
            ps.setString(6, r.getImagePath());
            ps.setInt(7, r.getRestaurantId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
