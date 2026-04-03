package dao;

import db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class OrderDAO {

    public void placeOrder(int userId, double totalAmount) {

        try {
            // Step 1: Get Connection
            Connection con = DBConnection.getConnection();

            // Step 2: SQL Query
            String query = "INSERT INTO orders(user_id, total_amount) VALUES (?, ?)";

            // Step 3: Prepare Statement
            PreparedStatement ps = con.prepareStatement(query);

            // Step 4: Set Values
            ps.setInt(1, userId);
            ps.setDouble(2, totalAmount);

            // Step 5: Execute
            int rows = ps.executeUpdate();

            // Step 6: Output
            if (rows > 0) {
                System.out.println("✅ Order Placed Successfully!");
            } else {
                System.out.println("❌ Order Failed!");
            }

            // Step 7: Close Connection (optional but good practice)
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error in placing order:");
            e.printStackTrace();
        }
    }
}