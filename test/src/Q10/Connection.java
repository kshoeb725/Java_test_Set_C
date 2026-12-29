package Q10;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Connection {
	public static java.sql.Connection getConnection() throws ClassNotFoundException{
		Connection connection =null;
		Class.forName("mysql.cj.jdbc.Driver");
		
		try (java.sql.Connection connection = DriverManager.getConnection("mysql:jdbc://localhost:3306/test","root","")) {
			return connection;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return getConnection();
		
	}

}
