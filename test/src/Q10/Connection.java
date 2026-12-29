package Q10;

import java.sql.*;

public class Connection {
    public static java.sql.Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/hospital",
            "root",
            ""
        );
    }
}
