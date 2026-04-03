package dao;
import java.sql.*;
import db.DBConnection;

public class UserDAO {

    public void register(String username, String password, String email) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO users(username,password,email) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, email);

            ps.executeUpdate();
            System.out.println("User Registered!");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public boolean login(String username, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}