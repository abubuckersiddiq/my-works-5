package mock;
import java.sql.*;
import java.util.*;
public class search_by_id {
	static Scanner sidd = new Scanner(System.in);
	public static void main(String[] args) {
		Connection c = null;
		System.out.println("enter your ID");
		int ID = sidd.nextInt();
		int quantity = 0; 
		String name = null , description = null;
		double price = 0;
		try {
			//step 1: 
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//step 2:\
			c = DriverManager.getConnection("jdbc:mysql://localhost:3306/product_db","root","root");
			
			//step 3:
			
			PreparedStatement ps = c.prepareStatement("select * from product where ID = ?");
			
			ps.setInt(1, ID);
			
			//step 4:
			ResultSet rs= ps.executeQuery();
			
			while(rs.next())
			{
				name = rs.getString("name");
				description = rs.getString("description");
				price = rs.getDouble("price");
				quantity = rs.getInt("quantity");
				
				System.out.println("ID  = "+ ID);
				System.out.println("Name = "+name);
				System.out.println("Description = "+description);
				System.out.println("price = "+ price);
				System.out.println("quantity = "+quantity);
				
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
