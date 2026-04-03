package dao;
import java.sql.*;
import db.DBConnection;

public class ProductDAO {

    public void showProducts() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM products");

            while(rs.next()) {
                System.out.println(
                    rs.getInt("product_id") + " " +
                    rs.getString("name") + " ₹" +
                    rs.getDouble("price")
                );
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}