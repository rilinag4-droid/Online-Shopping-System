package dao;

import java.sql.*;
import db.DBConnection;

public class CartDAO {

    public void addToCart(int userId, int productId, int qty) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO cart(user_id, product_id, quantity) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, userId);
            ps.setInt(2, productId);
            ps.setInt(3, qty);

            ps.executeUpdate();
            System.out.println("Added to Cart!");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}