package mock;
import java.sql.*;
import java.util.*;
public class update {
	static Scanner sidd = new Scanner (System.in);
	public static void main(String[] args) {
		Connection c = null;
		System.out.println("Enter your ID:");
		int ID = sidd.nextInt();
		sidd.nextLine();
		System.out.println("Enter your name:");
		String name = sidd.nextLine();
		
		System.out.println("Enter your Description");
		String description = sidd.nextLine();
		System.out.println("Enter your Price");
		double price = sidd.nextDouble();
		
		System.out.println("Enter quantity");
		int quantity = sidd.nextInt();
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			c = DriverManager.getConnection("jdbc:mysql://localhost:3306/product_db","root","root");
			
			//Statement s = c.createStatement();
			
			PreparedStatement ps = c.prepareStatement("update product set name = ? , description =? , price = ? , quantity = ? where ID = ?");
			//                   												 1,               2,          3,             4,           5
			ps.setInt(4, quantity);
			ps.setInt(5, ID);
			ps.setDouble(3, price);
			ps.setString(1, name);
			ps.setString(2, description);
			
			
			//step 4:
			ps.executeUpdate();
														
//			ResultSet rs = ps.executeQuery();
			//step 5:
			try {
				c.close();
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
	
		
			
			
			
		}catch(ClassNotFoundException |SQLException e) {
			e.printStackTrace();
		}
		
	}

}
