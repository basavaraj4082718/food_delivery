package com.hotel.daoimp;

import java.sql.*;
import java.util.*;

import com.hotel.dao.MenuDao;
import com.hotel.models.Menu;
import com.hotel.utils.DbConnection;

public class MenuDaoImp implements MenuDao {

    DbConnection db = new DbConnection();
    private Connection connect = db.connectToDb();

    private final String ADD_MENU =
        "INSERT INTO menu (restaurant_id, item_name, description, price, is_available, image_path) " +
        "VALUES (?, ?, ?, ?, ?, ?)";

    private final String GET_MENU =
        "SELECT * FROM menu WHERE menu_id = ?";

    private final String GET_ALL_MENU =
        "SELECT * FROM menu";

    private final String GET_MENU_BY_RESTAURANT =
        "SELECT * FROM menu WHERE restaurant_id = ?";

    private final String DELETE_MENU =
        "DELETE FROM menu WHERE menu_id = ?";

    @Override
    public void addMenu(Menu menu) {

        try (PreparedStatement ps = connect.prepareStatement(ADD_MENU)) {

            ps.setInt(1, menu.getRestaurantId());
            ps.setString(2, menu.getItemName());
            ps.setString(3, menu.getDescription());
            ps.setDouble(4, menu.getPrice());
            ps.setBoolean(5, menu.isAvailable());
            ps.setString(6, menu.getImagePath());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Menu getMenu(int id) {

        Menu menu = null;

        try (PreparedStatement ps = connect.prepareStatement(GET_MENU)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                menu = new Menu();
                menu.setMenuId(rs.getInt("menu_id"));
                menu.setRestaurantId(rs.getInt("restaurant_id"));
                menu.setItemName(rs.getString("item_name"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getInt("price"));
                menu.setAvailable(rs.getBoolean("is_available"));
                menu.setImagePath(rs.getString("image_path"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return menu;
    }

    @Override
    public List<Menu> getAllMenu() {

        List<Menu> list = new ArrayList<>();

        try (PreparedStatement ps = connect.prepareStatement(GET_ALL_MENU);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Menu menu = new Menu();
                menu.setMenuId(rs.getInt("menu_id"));
                menu.setRestaurantId(rs.getInt("restaurant_id"));
                menu.setItemName(rs.getString("item_name"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getInt("price"));
                menu.setAvailable(rs.getBoolean("is_available"));
                menu.setImagePath(rs.getString("image_path"));

                list.add(menu);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void deleteMenu(int id) {

        try (PreparedStatement ps = connect.prepareStatement(DELETE_MENU)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Menu updateMenu(int id) {
        return getMenu(id);
    }

    @Override
    public List<Menu> getMenuByRestaurantById(int id) {

        List<Menu> list = new ArrayList<>();

        try (PreparedStatement ps =
                     connect.prepareStatement(GET_MENU_BY_RESTAURANT)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Menu menu = new Menu();
                menu.setMenuId(rs.getInt("menu_id"));
                menu.setRestaurantId(rs.getInt("restaurant_id"));
                menu.setItemName(rs.getString("item_name"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getInt("price"));
                menu.setAvailable(rs.getBoolean("is_available"));
                menu.setImagePath(rs.getString("image_path"));

                list.add(menu);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
