package mock;
import java.sql.*;
import java.util.*;
public class Delete {
	static Scanner sidd = new Scanner(System.in);
	public static void main(String[] args) {
		Connection c = null;
		System.out.println("enter your ID");
		int ID = sidd.nextInt();
		try {
			//step 1: 
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//step 2:\
			c = DriverManager.getConnection("jdbc:mysql://localhost:3306/product_db","root","root");
			
			//step 3:
			
			PreparedStatement ps = c.prepareStatement("delete from product where ID = ?");
			
			ps.setInt(1, ID);
			
			//step 4:
			ps.executeUpdate();
			
			
			

			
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
			System.out.println("Record Deleted Successfully");
			
			
		}
		catch(SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		
	}

}
