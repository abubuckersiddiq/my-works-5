package mock;
import java.sql.*;
import java.util.*;
public class ADD_product {
	static Scanner sidd = new Scanner(System.in);
	public static void main(String[] args) {
		Connection c= null;
		System.out.print("How many Records you want to insert");
		int count = sidd.nextInt();
		
		for (int i = 1; i<= count; i++) {
			System.out.println("Enter ID");
			int ID = sidd.nextInt();
			sidd.nextLine();
			System.out.println("Enter Name");
			String name = sidd.nextLine();
			System.out.println("Enter the Descrpition");
			String description = sidd.nextLine();
			System.out.println("Enter price");
			Double price = sidd.nextDouble();
			System.out.println("Enter the quantity");
			int quantity = sidd.nextInt();
			sidd.nextLine();
			
			try {
				//step 1 ::
				Class.forName("com.mysql.cj.jdbc.Driver");
				
				//step :2
				c = DriverManager.getConnection("jdbc:mysql://localhost:3306/product_db","root", "root");
				
				//step 3:
				PreparedStatement ps = c.prepareStatement("INSERT INTO product (ID, name, description,price,quantity) values (?,?,?,?,?)");
				ps.setInt(1, ID);
				ps.setString(2,name);
				ps.setString(3,description);
				ps.setDouble(4,price);
				ps.setInt(5, quantity);
				//step 4:
				ps.executeUpdate();
				
				//step 5:
				//close
				System.out.println("Data inserted");
				}
			

			catch(ClassNotFoundException |SQLException e) {
					e.printStackTrace();
					System.out.println("catch block got executed");
				}
			
			finally {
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
			}
			
	}
	

}
