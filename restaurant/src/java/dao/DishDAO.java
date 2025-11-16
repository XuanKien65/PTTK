/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author ADMIN
 */
import model.Dish;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import utils.DBConnection;

public class DishDAO {
    public List<Dish> getAllDishes() {
        List<Dish> dishList = new ArrayList<>();
        String sql = "SELECT id ,name, price, description, category FROM tblDish";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
        
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                float price = rs.getFloat("price");
                String description = rs.getString("description");
                String category = rs.getString("category");
                Dish dish = new Dish(name, price, description, category); 
                dish.setId(id);
                dishList.add(dish);
            }
        } catch (SQLException e) {
            System.out.println("Error");
            e.printStackTrace();
        }
        return dishList;
    }
    
    public boolean addDish(Dish dish) {
        String sql = "INSERT INTO tblDish(name, price, description, category) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dish.getName());
            ps.setFloat(2, dish.getPrice());
            ps.setString(3, dish.getDescription());
            ps.setString(4, dish.getCategory());
            return ps.executeUpdate() > 0;  
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;  
    }
    
    public boolean checkDishExists(String name) {
        String sql = "SELECT 1 FROM tblDish WHERE name = ?"; 

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next(); 
            }

        } catch (SQLException e) {
            System.out.println("Lỗi khi kiểm tra tên món ăn:");
            e.printStackTrace();
        }

        return false; 
    }
}