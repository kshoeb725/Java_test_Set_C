package Q14;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OperationImplementator implements Operation {

	@Override
	public void insert(int id, String name) {
		PreparedStatement preparedStatement;
		try {
			preparedStatement = Connection.getConnection().prepareStatement("Insert into emp values(?,?,?)");
			preparedStatement.setInt(1, id);
			preparedStatement.setString(2, name);
			
			preparedStatement.execute();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void update(int id, String name) {
		// TODO Auto-generated method stub
		PreparedStatement preparedStatement;
		try {
			preparedStatement = Connection.getConnection().prepareStatement("update emp set name =? where id =?");
			preparedStatement.setInt(1, id);
			preparedStatement.setString(2, name);
			
			preparedStatement.execute();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
