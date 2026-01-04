package mock;
import java.sql.*;
import java.util.*;
public class stock_alert {
	static Scanner sidd= new Scanner(System.in);
	public static void main(String[] args) {
		Connection c = null;
		System.out.println("LOW Stock Availability!!");
		try {

			//step 1: 
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//step 2:\
			c = DriverManager.getConnection("jdbc:mysql://localhost:3306/product_db","root","root");
			
			//step 3:
			
			PreparedStatement ps = c.prepareStatement("select name , quantity  from product WHERE quantity IN (1, 2)");
			//ps.setInt( "stock");
			
			//step 4:
			ResultSet rs= ps.executeQuery();
			while(rs.next()) {
				//int ID = rs.getInt("ID");
				String Name = rs.getString("name");
				//String description = rs.getString("description");
				//double Price = rs.getDouble("price");
				int quantity = rs.getInt("quantity");
				
				//System.out.println("ID ="+ID);
				System.out.println("Name ="+Name);
				//System.out.println("Description ="+description);
				//System.out.println("price ="+Price);
				System.out.println("quantity ="+quantity);
				
				
			}
		
			

			
			//step 5:
			try {
				if(c!= null)
				{
					c.close();
				}
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			
			
		}
		catch(SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

}
