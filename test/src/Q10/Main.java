package Q10;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {
	public static void main(String[] args) throws ClassNotFoundException {
		
		String username ="user";
		String Password ="pass";
		
		ResultSet resultSet = null;
		try {
			resultSet = Connection.getConnection().prepareStatement("select* from user").executeQuery();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			if(resultSet.getString(1) == username && resultSet.getString(2)==Password) {
				System.out.println("login succesfully");
				
			}else {
				System.out.println("not succesfully");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
