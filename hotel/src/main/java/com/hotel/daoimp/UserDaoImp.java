package com.hotel.daoimp;

import java.sql.*;
import java.util.*;

import com.hotel.dao.UserDao;
import com.hotel.models.User;
import com.hotel.utils.DbConnection;

public class UserDaoImp implements UserDao {

    DbConnection db = new DbConnection();
    private Connection connect = db.connectToDb();

    private final String ADD_USER =
            "INSERT INTO users (username, password, email, phone, address) VALUES (?, ?, ?, ?, ?)";

    private final String GET_USER =
            "SELECT * FROM users WHERE email = ?";

    private final String GET_ALL_USER =
            "SELECT * FROM users";

    private final String DELETE_USER =
            "DELETE FROM users WHERE user_id = ?";

    private final String UPDATE_USER =
            "UPDATE users SET password=?, email=?, phone=?, address=? WHERE user_id=?";

    @Override
    public int addUser(User user) throws SQLException {

        PreparedStatement ps = connect.prepareStatement(ADD_USER);

        ps.setString(1, user.getUsername());
        ps.setString(2, user.getPassword());
        ps.setString(3, user.getEmail());
        ps.setLong(4, user.getPhone());
        ps.setString(5, user.getAddress());

        return ps.executeUpdate();
    }

    @Override
    public User getUser(String userEmail) {

        User user = null;

        try (PreparedStatement ps = connect.prepareStatement(GET_USER)) {

            ps.setString(1, userEmail);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new User(
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("email"),
                        rs.getLong("phone"),
                        rs.getString("address")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public List<User> getAllUsers() {

        List<User> list = new ArrayList<>();

        try (PreparedStatement ps = connect.prepareStatement(GET_ALL_USER);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new User(
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("email"),
                        rs.getLong("phone"),
                        rs.getString("address")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void deleteUser(int id) {

        try (PreparedStatement ps = connect.prepareStatement(DELETE_USER)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateUser(User user) {

        try (PreparedStatement ps = connect.prepareStatement(UPDATE_USER)) {

            ps.setString(1, user.getPassword());
            ps.setString(2, user.getEmail());
            ps.setLong(3, user.getPhone());
            ps.setString(4, user.getAddress());
            ps.setInt(5, user.getUserId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
