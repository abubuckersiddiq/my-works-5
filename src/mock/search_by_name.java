package mock;
import java.sql.*;
import java.util.*;
public class search_by_name {
	static Scanner sidd = new Scanner (System.in);
	public static void main(String[] args) {
		Connection c = null;
		try {
			System.out.println("Enter a name");
			String name = sidd.nextLine();
			//step 1: 
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//step 2:\
			c = DriverManager.getConnection("jdbc:mysql://localhost:3306/product_db","root","root");
			
			//step 3:
			
			PreparedStatement ps = c.prepareStatement("select * from product where name LIKE ?");
			
			ps.setString(1,"%"+name+"%");
			//step 4:
			ResultSet rs= ps.executeQuery();
			while(rs.next()) {
				int ID = rs.getInt("ID");
				String Name = rs.getString("name");
				String description = rs.getString("description");
				double price = rs.getDouble("price");
				int quantity = rs.getInt("quantity");
				
				System.out.println("ID ="+ID);
				System.out.println("Name ="+Name);
				System.out.println("Description ="+description);
				System.out.println("price ="+price);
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
