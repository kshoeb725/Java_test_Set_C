package Q10;

import java.sql.*;

public class Main {
    public static void main(String[] args) {

        String username = "admin";
        String password = "admin123";

        try {
            java.sql.Connection con = Connection.getConnection();

            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Authentication Successful");
                System.out.println("Authorization Successful");
                System.out.println("Welcome Admin");
            } else {
                System.out.println("Invalid Username or Password");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
