package mock;
import java.sql.*;
public class view_all {
	public static void main(String[] args) {
		Connection c =  null;
		int ID = 0 , quantity=0;
		String name = null , description = null;
		double price =0;
		try {
			//step 1 ::
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//step :2
			c = DriverManager.getConnection("jdbc:mysql://localhost:3306/product_db","root", "root");
			
			//step 3:]
			Statement s = c.createStatement();
			
			//step 4:
			ResultSet re =s.executeQuery("select * from product");
			while(re.next())
			{
				 ID = re.getInt(1);
				 name = re.getString(2);
				 description = re.getString(3);
				 price = re.getDouble(4);
				 quantity = re.getInt(5);
				 
				 System.out.println("ID="+ID);
					System.out.println("Name="+name);
					System.out.println("description ="+description);
					System.out.println("price = "+price);
					System.out.println("quantity ="+quantity);
				
			}
				
			
//			s.executeQuery("select * from porduct");
			//step 5:
			try {
				c.close();
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
	
			
			
			
			
		}catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
