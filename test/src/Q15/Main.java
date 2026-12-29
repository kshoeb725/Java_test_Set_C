package Q15;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Main {
	
	public static void main(String[] args) throws IOException {
		try {
			FileInputStream fileInputStream = new FileInputStream("C:\\Users\\SHOEB KHAN\\eclipse-workspace3\\test\\src\\Q15\\info");
			
			Properties properties = new Properties();
			properties.load(fileInputStream);
			
			System.out.println(properties.getProperty("username"));
			System.out.println(properties.getProperty("password"));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
